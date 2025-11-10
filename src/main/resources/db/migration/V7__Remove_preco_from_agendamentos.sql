-- ============================================
-- V7 - Remover coluna PRECO da tabela AGENDAMENTOS
-- Motivo: Campo redundante - preço já está disponível através da relação com SERVICOS
-- O preço deve ser sempre derivado do serviço associado ao agendamento
-- ============================================

-- Primeiro, remover a constraint NOT NULL se existir
ALTER TABLE agendamentos ALTER COLUMN preco DROP NOT NULL;

-- Remover coluna 'preco' da tabela agendamentos
ALTER TABLE agendamentos DROP COLUMN IF EXISTS preco;