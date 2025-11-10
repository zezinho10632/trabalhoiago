-- ============================================
-- V5 - Adicionar coluna PRECO na tabela AGENDAMENTOS
-- Motivo: API utiliza campo 'preco' em CriarAgendamentoRequest,
--         porém a tabela não possui essa coluna, causando erro 500
-- ============================================

-- Adicionar coluna 'preco' caso não exista
ALTER TABLE agendamentos ADD COLUMN IF NOT EXISTS preco NUMERIC(10,2);

-- Garantir valor para registros existentes
UPDATE agendamentos SET preco = COALESCE(preco, 0);

-- Tornar coluna obrigatória
ALTER TABLE agendamentos ALTER COLUMN preco SET NOT NULL;