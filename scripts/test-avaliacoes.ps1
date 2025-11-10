Param(
  [string]$BaseUrl = "http://localhost:8081",
  [string]$AdminEmail = "admin@barbearia.com",
  [string]$AdminSenha = "admin123"
)

function Write-Step($msg) {
  Write-Host "[STEP] $msg" -ForegroundColor Cyan
}

function Write-Ok($msg) {
  Write-Host "[OK]   $msg" -ForegroundColor Green
}

function Write-Err($msg) {
  Write-Host "[ERR]  $msg" -ForegroundColor Red
}

$ErrorActionPreference = 'Stop'

try {
  Write-Step "Login como admin"
  $loginBody = @{ email = $AdminEmail; senha = $AdminSenha } | ConvertTo-Json
  $authResp = Invoke-RestMethod -Method POST -Uri "$BaseUrl/api/auth/login" -ContentType 'application/json' -Body $loginBody
  if (-not $authResp -or -not $authResp.token) { throw "Resposta de login inválida" }
  $token = $authResp.token
  $headers = @{ Authorization = "Bearer $token"; 'Content-Type' = 'application/json' }
  Write-Ok "Token obtido"

  Write-Step "Coletar usuários"
  $usuarios = Invoke-RestMethod -Method GET -Uri "$BaseUrl/api/usuarios" -Headers $headers
  $cliente = $usuarios | Where-Object { ($_.tipoUsuario -eq 'CLIENTE') -or ($_.tipoUsuario -eq 'cliente') } | Select-Object -First 1
  $barbeiro = $usuarios | Where-Object { ($_.tipoUsuario -eq 'BARBEIRO') -or ($_.tipoUsuario -eq 'barbeiro') } | Select-Object -First 1
  if (-not $cliente) { throw "Nenhum cliente encontrado" }
  if (-not $barbeiro) { throw "Nenhum barbeiro encontrado" }
  Write-Ok "Cliente=$($cliente.nome) ($($cliente.id)), Barbeiro=$($barbeiro.nome) ($($barbeiro.id))"

  Write-Step "Coletar barbearias"
  $barbearias = Invoke-RestMethod -Method GET -Uri "$BaseUrl/api/barbearias" -Headers $headers
  $barbearia = $barbearias | Where-Object { $_.nome -eq 'Barbearia Premium' } | Select-Object -First 1
  if (-not $barbearia) { $barbearia = $barbearias | Select-Object -First 1 }
  if (-not $barbearia) { throw "Nenhuma barbearia encontrada" }
  Write-Ok "Barbearia=$($barbearia.nome) ($($barbearia.id))"

  Write-Step "Validar vínculo barbeiro-barbearia"
  $relacoes = Invoke-RestMethod -Method GET -Uri "$BaseUrl/api/barbeiro-barbearia" -Headers $headers
  $relacao = $relacoes | Where-Object { $_.barbearia.id -eq $barbearia.id -and $_.barbeiro.id -eq $barbeiro.id -and $_.ativo } | Select-Object -First 1
  if (-not $relacao) {
    $relacao = $relacoes | Where-Object { $_.ativo } | Select-Object -First 1
    if ($relacao) {
      $barbearia = $relacao.barbearia
      $barbeiro = $relacao.barbeiro
      Write-Ok "Usando vínculo ativo: Barbeiro=$($barbeiro.nome) Barbearia=$($barbearia.nome)"
    } else {
      throw "Nenhuma relação ativa barbeiro-barbearia encontrada"
    }
  } else {
    Write-Ok "Vínculo verificado para Barbeiro=$($barbeiro.nome) e Barbearia=$($barbearia.nome)"
  }

  Write-Step "Coletar serviços da barbearia"
  $servicos = Invoke-RestMethod -Method GET -Uri "$BaseUrl/api/servicos" -Headers $headers
  # Seleciona primeiro serviço ativo; se não houver, cria um
  $servico = $servicos | Where-Object { $_.ativo -eq $true } | Select-Object -First 1
  if (-not $servico) {
    Write-Step "Nenhum serviço ativo encontrado; criando serviço padrão"
    $novoServicoBody = @{ 
      nome = "Corte Padrão"
      descricao = "Serviço gerado para testes"
      preco = 50.00
      duracaoMinutos = 30
    } | ConvertTo-Json
    $servico = Invoke-RestMethod -Method POST -Uri "$BaseUrl/api/servicos?barbeariaId=$($barbearia.id)" -Headers $headers -Body $novoServicoBody
    Write-Ok "Serviço criado: $($servico.nome) ($($servico.id))"
  }
  Write-Ok "Serviço=$($servico.nome) ($($servico.id)) Preço=$($servico.preco)"

  Write-Step "Criar agendamento para amanhã"
  $dt = [DateTime]::Now.AddDays(1).AddHours(1)
  $dtStr = $dt.ToString("yyyy-MM-dd'T'HH:mm:ss")
  $agBody = @{ 
    clienteId = $cliente.id
    barbeiroId = $barbeiro.id
    barbeariaId = $barbearia.id
    servicoId = $servico.id
    dataHoraAgendamento = $dtStr
    observacoes = "Teste avaliações"
  } | ConvertTo-Json
  $agResp = Invoke-RestMethod -Method POST -Uri "$BaseUrl/api/agendamentos" -Headers $headers -Body $agBody
  $agendamentoId = $agResp.id
  Write-Ok "Agendamento criado ($agendamentoId) com status $($agResp.status)"

  # Atualizar status sequencialmente até CONCLUIDO
  foreach ($status in @('CONFIRMADO','EM_ANDAMENTO','CONCLUIDO')) {
    Write-Step "Atualizar agendamento para $status"
    $updBody = @{ status = $status } | ConvertTo-Json
    $agResp = Invoke-RestMethod -Method PUT -Uri "$BaseUrl/api/agendamentos/$agendamentoId" -Headers $headers -Body $updBody
    Write-Ok "Status agora: $($agResp.status)"
  }

  Write-Step "Criar avaliação de barbeiro"
  $avBarbBody = @{ 
    clienteId = $cliente.id
    barbeiroId = $barbeiro.id
    agendamentoId = $agendamentoId
    nota = 5
    comentario = "Excelente corte"
  } | ConvertTo-Json
  $avBarbResp = Invoke-RestMethod -Method POST -Uri "$BaseUrl/api/avaliacoes-barbeiro" -Headers $headers -Body $avBarbBody
  Write-Ok "Avaliação barbeiro criada ($($avBarbResp.id)) Nota=$($avBarbResp.nota)"

  Write-Step "Criar avaliação de barbearia"
  $avBarbShopBody = @{ 
    clienteId = $cliente.id
    barbeariaId = $barbearia.id
    agendamentoId = $agendamentoId
    nota = 4
    comentario = "Ambiente muito bom"
  } | ConvertTo-Json
  $avBarbShopResp = Invoke-RestMethod -Method POST -Uri "$BaseUrl/api/avaliacoes-barbearia" -Headers $headers -Body $avBarbShopBody
  Write-Ok "Avaliação barbearia criada ($($avBarbShopResp.id)) Nota=$($avBarbShopResp.nota)"

  Write-Step "Listar avaliações para confirmar persistência"
  $listBarb = Invoke-RestMethod -Method GET -Uri "$BaseUrl/api/avaliacoes-barbeiro" -Headers $headers
  $listShop = Invoke-RestMethod -Method GET -Uri "$BaseUrl/api/avaliacoes-barbearia" -Headers $headers
  Write-Ok ("Total avaliações barbeiro: " + ($listBarb | Measure-Object | Select-Object -ExpandProperty Count))
  Write-Ok ("Total avaliações barbearia: " + ($listShop | Measure-Object | Select-Object -ExpandProperty Count))

  Write-Step "Resumo"
  Write-Host "Agendamento: $agendamentoId" -ForegroundColor Yellow
  Write-Host "Avaliação Barbeiro: $($avBarbResp.id) Nota=$($avBarbResp.nota)" -ForegroundColor Yellow
  Write-Host "Avaliação Barbearia: $($avBarbShopResp.id) Nota=$($avBarbShopResp.nota)" -ForegroundColor Yellow

} catch {
  Write-Err $_
  if ($_.Exception.Response) {
    try {
      $respStream = $_.Exception.Response.GetResponseStream()
      $reader = New-Object System.IO.StreamReader($respStream)
      $body = $reader.ReadToEnd()
      Write-Err "HTTP Body: $body"
    } catch {}
  }
  exit 1
}

exit 0