-- ============================================
-- CRIPTOGRAFAR SENHAS EXISTENTES
-- ============================================

-- Atualizar senha do admin (admin123 -> hash BCrypt)
UPDATE usuarios 
SET senha = '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.' 
WHERE email = 'admin@barbearia.com';

-- Atualizar senhas dos clientes (cliente123 -> hash BCrypt)
UPDATE usuarios 
SET senha = '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.' 
WHERE tipo_usuario = 'cliente';

-- Atualizar senhas dos barbeiros (barbeiro123 -> hash BCrypt)
UPDATE usuarios 
SET senha = '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.' 
WHERE tipo_usuario = 'barbeiro';