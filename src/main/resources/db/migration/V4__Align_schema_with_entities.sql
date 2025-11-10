-- ============================================
-- V4 - Alinhar schema SQL às entidades JPA
-- Ajusta colunas, constraints e FKs para corresponderem ao modelo atual
-- ============================================

-- 1) usuarios.tipo_usuario: mudar constraint para valores em UPPERCASE e normalizar dados
ALTER TABLE usuarios DROP CONSTRAINT IF EXISTS usuarios_tipo_usuario_check;
-- Normalizar dados existentes antes de aplicar a nova constraint
UPDATE usuarios SET tipo_usuario = UPPER(tipo_usuario);
ALTER TABLE usuarios ADD CONSTRAINT usuarios_tipo_usuario_check
    CHECK (tipo_usuario IN ('CLIENTE','BARBEIRO','ADMIN'));

-- 2) agendamentos: consolidar data/hora em uma coluna TIMESTAMP e alinhar status
ALTER TABLE agendamentos ADD COLUMN data_hora_agendamento TIMESTAMP;
-- Combinar data (DATE) com horário (TIME) corretamente para TIMESTAMP
UPDATE agendamentos SET data_hora_agendamento = (data_agendamento + horario_inicio);
ALTER TABLE agendamentos ALTER COLUMN data_hora_agendamento SET NOT NULL;
ALTER TABLE agendamentos DROP COLUMN IF EXISTS data_agendamento;
ALTER TABLE agendamentos DROP COLUMN IF EXISTS horario_inicio;
ALTER TABLE agendamentos DROP COLUMN IF EXISTS horario_fim;

-- Atualizar constraint do status para valores em UPPERCASE usados pelo Enum
ALTER TABLE agendamentos DROP CONSTRAINT IF EXISTS agendamentos_status_check;
-- Normalizar dados existentes para UPPERCASE antes de aplicar a nova constraint
UPDATE agendamentos SET status = UPPER(status);
ALTER TABLE agendamentos ADD CONSTRAINT agendamentos_status_check
  CHECK (status IN ('AGENDADO','CONFIRMADO','EM_ANDAMENTO','CONCLUIDO','CANCELADO','NAO_COMPARECEU'));

-- Atualizar índice de data
DROP INDEX IF EXISTS idx_agendamentos_data;
CREATE INDEX IF NOT EXISTS idx_agendamentos_data_hora ON agendamentos(data_hora_agendamento);

-- 3) horarios_funcionamento: usar Enum STRING para dia_semana e adicionar campos faltantes
-- Remover antigo check (inteiro 0..6) antes de alterar o tipo
ALTER TABLE horarios_funcionamento DROP CONSTRAINT IF EXISTS horarios_funcionamento_dia_semana_check;
ALTER TABLE horarios_funcionamento ADD COLUMN IF NOT EXISTS horario_almoco_inicio TIME;
ALTER TABLE horarios_funcionamento ADD COLUMN IF NOT EXISTS horario_almoco_fim TIME;
ALTER TABLE horarios_funcionamento ADD COLUMN IF NOT EXISTS data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP;
ALTER TABLE horarios_funcionamento ADD COLUMN IF NOT EXISTS data_atualizacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP;
ALTER TABLE horarios_funcionamento ALTER COLUMN dia_semana TYPE VARCHAR(20) USING 
    CASE dia_semana 
        WHEN 0 THEN 'DOMINGO'
        WHEN 1 THEN 'SEGUNDA'
        WHEN 2 THEN 'TERCA'
        WHEN 3 THEN 'QUARTA'
        WHEN 4 THEN 'QUINTA'
        WHEN 5 THEN 'SEXTA'
        WHEN 6 THEN 'SABADO'
    END;

-- Adicionar novo check com valores permitidos do Enum
ALTER TABLE horarios_funcionamento ADD CONSTRAINT horarios_funcionamento_dia_semana_check
    CHECK (dia_semana IN ('DOMINGO','SEGUNDA','TERCA','QUARTA','QUINTA','SEXTA','SABADO'));

-- 4) fotos_barbearias: renomear colunas e adicionar descricao
ALTER TABLE fotos_barbearias RENAME COLUMN principal TO foto_principal;
ALTER TABLE fotos_barbearias RENAME COLUMN data_upload TO data_criacao;
ALTER TABLE fotos_barbearias ADD COLUMN IF NOT EXISTS descricao VARCHAR(200);
ALTER TABLE fotos_barbearias ALTER COLUMN foto_principal SET DEFAULT false;
ALTER TABLE fotos_barbearias ALTER COLUMN foto_principal SET NOT NULL;

-- 5) fotos_barbeiros: migrar FK para usuarios, renomear colunas e adicionar descricao
ALTER TABLE fotos_barbeiros ADD COLUMN IF NOT EXISTS barbeiro_id UUID;
UPDATE fotos_barbeiros fb
SET barbeiro_id = bb.barbeiro_id
FROM barbeiros_barbearias bb
WHERE fb.barbeiro_barbearia_id = bb.id AND fb.barbeiro_id IS NULL;

ALTER TABLE fotos_barbeiros DROP CONSTRAINT IF EXISTS fotos_barbeiros_barbeiro_barbearia_id_fkey;
ALTER TABLE fotos_barbeiros DROP COLUMN IF EXISTS barbeiro_barbearia_id;
ALTER TABLE fotos_barbeiros ADD CONSTRAINT fk_fotos_barbeiros_barbeiro FOREIGN KEY (barbeiro_id) REFERENCES usuarios(id) ON DELETE CASCADE;
ALTER TABLE fotos_barbeiros ALTER COLUMN barbeiro_id SET NOT NULL;

ALTER TABLE fotos_barbeiros RENAME COLUMN principal TO foto_principal;
ALTER TABLE fotos_barbeiros RENAME COLUMN data_upload TO data_criacao;
ALTER TABLE fotos_barbeiros ALTER COLUMN foto_principal SET DEFAULT false;
ALTER TABLE fotos_barbeiros ALTER COLUMN foto_principal SET NOT NULL;
ALTER TABLE fotos_barbeiros ADD COLUMN IF NOT EXISTS descricao VARCHAR(200);

-- 6) avaliacoes_barbeiros: migrar FK para usuarios e adicionar timestamps
ALTER TABLE avaliacoes_barbeiros ADD COLUMN IF NOT EXISTS barbeiro_id UUID;
UPDATE avaliacoes_barbeiros ab
SET barbeiro_id = bb.barbeiro_id
FROM barbeiros_barbearias bb
WHERE ab.barbeiro_barbearia_id = bb.id AND ab.barbeiro_id IS NULL;

ALTER TABLE avaliacoes_barbeiros DROP CONSTRAINT IF EXISTS avaliacoes_barbeiros_barbeiro_barbearia_id_fkey;
ALTER TABLE avaliacoes_barbeiros DROP COLUMN IF EXISTS barbeiro_barbearia_id;
ALTER TABLE avaliacoes_barbeiros ADD CONSTRAINT fk_avaliacoes_barbeiros_barbeiro FOREIGN KEY (barbeiro_id) REFERENCES usuarios(id) ON DELETE CASCADE;
ALTER TABLE avaliacoes_barbeiros ALTER COLUMN barbeiro_id SET NOT NULL;

ALTER TABLE avaliacoes_barbeiros ADD COLUMN IF NOT EXISTS data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP;
ALTER TABLE avaliacoes_barbeiros ADD COLUMN IF NOT EXISTS data_atualizacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- Atualizar índice de barbeiro em avaliações de barbeiros
DROP INDEX IF EXISTS idx_avaliacoes_barbeiros_barbeiro;
CREATE INDEX IF NOT EXISTS idx_avaliacoes_barbeiros_barbeiro ON avaliacoes_barbeiros(barbeiro_id);

-- 7) avaliacoes_barbearias: alinhar timestamp com entidades
ALTER TABLE avaliacoes_barbearias RENAME COLUMN data_avaliacao TO data_criacao;
ALTER TABLE avaliacoes_barbearias ADD COLUMN IF NOT EXISTS data_atualizacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- 8) barbeiros_barbearias: adicionar coluna ativo e alinhar nome do timestamp
ALTER TABLE barbeiros_barbearias ADD COLUMN IF NOT EXISTS ativo BOOLEAN DEFAULT true;
ALTER TABLE barbeiros_barbearias ALTER COLUMN ativo SET NOT NULL;
ALTER TABLE barbeiros_barbearias RENAME COLUMN data_vinculo TO data_criacao;

-- 9) Padronizar senha do admin para credenciais de teste (admin123)
-- Hash BCrypt de 'admin123' (custo 10); ajuste conforme necessário
-- Nota: substitua pela hash desejada se tiver política diferente
UPDATE usuarios SET senha = '$2a$10$VjYqTnuVfC9TYvD6yHjMreTQYfYxZWV9IYQmXxT4VQSxq5T0nPiwK' WHERE email = 'admin@barbearia.com';

-- 10) Atualizar senhas dos demais perfis para 'cliente123' e 'barbeiro123' se desejado
-- (Opcional) Remover se quiser manter todos como 'admin123'
-- Exemplos de hashes; substitua se preferir outras políticas
-- UPDATE usuarios SET senha = '<bcrypt_cliente123>' WHERE tipo_usuario = 'CLIENTE';
-- UPDATE usuarios SET senha = '<bcrypt_barbeiro123>' WHERE tipo_usuario = 'BARBEIRO';