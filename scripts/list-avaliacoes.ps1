Param(
  [string]$BaseUrl = "http://localhost:8081",
  [string]$AdminEmail = "admin@barbearia.com",
  [string]$AdminSenha = "admin123",
  [string]$OutFile = "scripts/out-avaliacoes.json"
)

function Write-Step($msg) { Write-Host "[STEP] $msg" -ForegroundColor Cyan }
function Write-Ok($msg)   { Write-Host "[OK]   $msg" -ForegroundColor Green }
function Write-Err($msg)  { Write-Host "[ERR]  $msg" -ForegroundColor Red }

$ErrorActionPreference = 'Stop'

try {
  Write-Step "Login como admin"
  $loginBody = @{ email = $AdminEmail; senha = $AdminSenha } | ConvertTo-Json
  $authResp = Invoke-RestMethod -Method POST -Uri "$BaseUrl/api/auth/login" -ContentType 'application/json' -Body $loginBody
  if (-not $authResp -or -not $authResp.token) { throw "Resposta de login inválida" }
  $token = $authResp.token
  $headers = @{ Authorization = "Bearer $token" }
  Write-Ok "Token obtido"

  Write-Step "Listar avaliações"
  $listBarb = Invoke-RestMethod -Method GET -Uri "$BaseUrl/api/avaliacoes-barbeiro" -Headers $headers
  $listShop = Invoke-RestMethod -Method GET -Uri "$BaseUrl/api/avaliacoes-barbearia" -Headers $headers

  $barbCount = ($listBarb | Measure-Object).Count
  $shopCount = ($listShop | Measure-Object).Count
  Write-Ok "Barbeiro: $barbCount | Barbearia: $shopCount"

  $lastBarb = $null
  $lastShop = $null
  if ($barbCount -gt 0) { $lastBarb = $listBarb | Select-Object -Last 1 }
  if ($shopCount -gt 0) { $lastShop = $listShop | Select-Object -Last 1 }

  $out = [ordered]@{
    barbeiroCount = $barbCount
    barbeariaCount = $shopCount
    lastBarbeiro   = $lastBarb
    lastBarbearia  = $lastShop
  } | ConvertTo-Json -Depth 6

  Set-Content -LiteralPath $OutFile -Value $out -Encoding UTF8
  Write-Ok "Arquivo gerado: $OutFile"

  if ($lastBarb) { Write-Host "Última avaliação barbeiro:" -ForegroundColor Yellow; $lastBarb | ConvertTo-Json -Depth 6 }
  if ($lastShop) { Write-Host "Última avaliação barbearia:" -ForegroundColor Yellow; $lastShop | ConvertTo-Json -Depth 6 }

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