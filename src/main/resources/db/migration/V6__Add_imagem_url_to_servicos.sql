-- Adiciona coluna de URL de imagem aos serviços
ALTER TABLE servicos ADD COLUMN IF NOT EXISTS imagem_url TEXT;