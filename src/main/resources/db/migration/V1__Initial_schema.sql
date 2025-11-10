-- ============================================
-- SCHEMA SQL - SISTEMA DE BARBEARIA
-- ============================================

-- Extensão para usar UUID
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- ============================================
-- TABELA: usuarios
-- Armazena todos os usuários do sistema
-- ============================================
CREATE TABLE usuarios (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    nome VARCHAR(100) NOT NULL,
    sobrenome VARCHAR(100) NOT NULL,
    telefone VARCHAR(20) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    foto_perfil TEXT,
    tipo_usuario VARCHAR(20) NOT NULL CHECK (tipo_usuario IN ('cliente', 'barbeiro', 'admin')),
    ativo BOOLEAN DEFAULT true,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- TABELA: barbearias
-- Armazena informações das barbearias
-- ============================================
CREATE TABLE barbearias (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    nome VARCHAR(200) NOT NULL,
    descricao TEXT,
    endereco TEXT NOT NULL,
    cidade VARCHAR(100) NOT NULL,
    estado VARCHAR(2) NOT NULL,
    cep VARCHAR(10) NOT NULL,
    latitude DECIMAL(10, 8),
    longitude DECIMAL(11, 8),
    telefone VARCHAR(20) NOT NULL,
    avaliacao_media DECIMAL(3, 2) DEFAULT 0.00,
    total_avaliacoes INTEGER DEFAULT 0,
    ativa BOOLEAN DEFAULT true,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- TABELA: barbeiros_barbearias
-- Relaciona barbeiros com suas barbearias
-- ============================================
CREATE TABLE barbeiros_barbearias (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    barbeiro_id UUID NOT NULL REFERENCES usuarios(id) ON DELETE CASCADE,
    barbearia_id UUID NOT NULL REFERENCES barbearias(id) ON DELETE CASCADE,
    proprietario BOOLEAN DEFAULT false,
    avaliacao_media DECIMAL(3, 2) DEFAULT 0.00,
    total_avaliacoes INTEGER DEFAULT 0,
    data_vinculo TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(barbeiro_id, barbearia_id)
);

-- ============================================
-- TABELA: fotos_barbearias
-- Armazena fotos das barbearias
-- ============================================
CREATE TABLE fotos_barbearias (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    barbearia_id UUID NOT NULL REFERENCES barbearias(id) ON DELETE CASCADE,
    url_foto TEXT NOT NULL,
    principal BOOLEAN DEFAULT false,
    data_upload TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- TABELA: fotos_barbeiros
-- Armazena fotos dos barbeiros
-- ============================================
CREATE TABLE fotos_barbeiros (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    barbeiro_barbearia_id UUID NOT NULL REFERENCES barbeiros_barbearias(id) ON DELETE CASCADE,
    url_foto TEXT NOT NULL,
    principal BOOLEAN DEFAULT false,
    data_upload TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- TABELA: servicos
-- Tabela de cortes/serviços oferecidos
-- ============================================
CREATE TABLE servicos (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    barbearia_id UUID NOT NULL REFERENCES barbearias(id) ON DELETE CASCADE,
    nome VARCHAR(200) NOT NULL,
    descricao TEXT,
    preco DECIMAL(10, 2) NOT NULL,
    duracao_minutos INTEGER NOT NULL,
    ativo BOOLEAN DEFAULT true,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- TABELA: horarios_funcionamento
-- Horários de funcionamento das barbearias
-- ============================================
CREATE TABLE horarios_funcionamento (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    barbearia_id UUID NOT NULL REFERENCES barbearias(id) ON DELETE CASCADE,
    dia_semana INTEGER NOT NULL CHECK (dia_semana BETWEEN 0 AND 6), -- 0=Domingo, 6=Sábado
    horario_abertura TIME NOT NULL,
    horario_fechamento TIME NOT NULL,
    ativo BOOLEAN DEFAULT true
);

-- ============================================
-- TABELA: agendamentos
-- Armazena os agendamentos dos clientes
-- ============================================
CREATE TABLE agendamentos (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    cliente_id UUID NOT NULL REFERENCES usuarios(id) ON DELETE CASCADE,
    barbeiro_id UUID NOT NULL REFERENCES usuarios(id) ON DELETE CASCADE,
    barbearia_id UUID NOT NULL REFERENCES barbearias(id) ON DELETE CASCADE,
    servico_id UUID NOT NULL REFERENCES servicos(id) ON DELETE CASCADE,
    data_agendamento DATE NOT NULL,
    horario_inicio TIME NOT NULL,
    horario_fim TIME NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'agendado' CHECK (status IN ('agendado', 'confirmado', 'em_andamento', 'concluido', 'cancelado', 'nao_compareceu')),
    observacoes TEXT,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- TABELA: avaliacoes_barbearias
-- Avaliações dos clientes para as barbearias
-- ============================================
CREATE TABLE avaliacoes_barbearias (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    cliente_id UUID NOT NULL REFERENCES usuarios(id) ON DELETE CASCADE,
    barbearia_id UUID NOT NULL REFERENCES barbearias(id) ON DELETE CASCADE,
    agendamento_id UUID REFERENCES agendamentos(id) ON DELETE SET NULL,
    nota INTEGER NOT NULL CHECK (nota BETWEEN 1 AND 5),
    comentario TEXT,
    data_avaliacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(cliente_id, agendamento_id)
);

-- ============================================
-- TABELA: avaliacoes_barbeiros
-- Avaliações dos clientes para os barbeiros
-- ============================================
CREATE TABLE avaliacoes_barbeiros (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    cliente_id UUID NOT NULL REFERENCES usuarios(id) ON DELETE CASCADE,
    barbeiro_barbearia_id UUID NOT NULL REFERENCES barbeiros_barbearias(id) ON DELETE CASCADE,
    agendamento_id UUID REFERENCES agendamentos(id) ON DELETE SET NULL,
    nota INTEGER NOT NULL CHECK (nota BETWEEN 1 AND 5),
    comentario TEXT,
    data_avaliacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(cliente_id, agendamento_id)
);

-- ============================================
-- ÍNDICES PARA MELHORAR PERFORMANCE
-- ============================================
CREATE INDEX idx_usuarios_email ON usuarios(email);
CREATE INDEX idx_usuarios_tipo ON usuarios(tipo_usuario);
CREATE INDEX idx_barbeiros_barbearias_barbeiro ON barbeiros_barbearias(barbeiro_id);
CREATE INDEX idx_barbeiros_barbearias_barbearia ON barbeiros_barbearias(barbearia_id);
CREATE INDEX idx_servicos_barbearia ON servicos(barbearia_id);
CREATE INDEX idx_agendamentos_cliente ON agendamentos(cliente_id);
CREATE INDEX idx_agendamentos_barbeiro ON agendamentos(barbeiro_id);
CREATE INDEX idx_agendamentos_data ON agendamentos(data_agendamento);
CREATE INDEX idx_avaliacoes_barbearias_barbearia ON avaliacoes_barbearias(barbearia_id);
CREATE INDEX idx_avaliacoes_barbeiros_barbeiro ON avaliacoes_barbeiros(barbeiro_barbearia_id);

-- ============================================
-- TRIGGER PARA ATUALIZAR data_atualizacao
-- ============================================
CREATE OR REPLACE FUNCTION atualizar_data_atualizacao()
RETURNS TRIGGER AS $$
BEGIN
    NEW.data_atualizacao = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trigger_usuarios_atualizacao
    BEFORE UPDATE ON usuarios
    FOR EACH ROW
    EXECUTE FUNCTION atualizar_data_atualizacao();

CREATE TRIGGER trigger_barbearias_atualizacao
    BEFORE UPDATE ON barbearias
    FOR EACH ROW
    EXECUTE FUNCTION atualizar_data_atualizacao();

CREATE TRIGGER trigger_servicos_atualizacao
    BEFORE UPDATE ON servicos
    FOR EACH ROW
    EXECUTE FUNCTION atualizar_data_atualizacao();

CREATE TRIGGER trigger_agendamentos_atualizacao
    BEFORE UPDATE ON agendamentos
    FOR EACH ROW
    EXECUTE FUNCTION atualizar_data_atualizacao();