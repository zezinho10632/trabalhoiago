-- ============================================
-- DADOS MOCKADOS
-- ============================================

-- Inserir Administrador
INSERT INTO usuarios (id, nome, sobrenome, telefone, email, senha, tipo_usuario, foto_perfil)
VALUES (
    'a1b2c3d4-e5f6-4a5b-8c9d-0e1f2a3b4c5d',
    'Admin',
    'Sistema',
    '71999999999',
    'admin@barbearia.com',
    'admin123',
    'admin',
    'https://i.pravatar.cc/300?img=33'
);

-- Inserir Clientes
INSERT INTO usuarios (id, nome, sobrenome, telefone, email, senha, tipo_usuario, foto_perfil)
VALUES 
(
    'c1d2e3f4-a5b6-4c5d-8e9f-0a1b2c3d4e5f',
    'João',
    'Silva',
    '71988888888',
    'joao.silva@email.com',
    'cliente123',
    'cliente',
    'https://i.pravatar.cc/300?img=12'
),
(
    'c2d3e4f5-b6a7-5d6e-9f0a-1b2c3d4e5f6a',
    'Maria',
    'Santos',
    '71977777777',
    'maria.santos@email.com',
    'cliente123',
    'cliente',
    'https://i.pravatar.cc/300?img=5'
),
(
    'c3d4e5f6-a7b8-6e7f-0a1b-2c3d4e5f6a7b',
    'Pedro',
    'Costa',
    '71966666666',
    'pedro.costa@email.com',
    'cliente123',
    'cliente',
    'https://i.pravatar.cc/300?img=15'
);

-- Inserir Barbeiros
INSERT INTO usuarios (id, nome, sobrenome, telefone, email, senha, tipo_usuario, foto_perfil)
VALUES 
(
    'b1c2d3e4-f5a6-4b5c-8d9e-0f1a2b3c4d5e',
    'Carlos',
    'Oliveira',
    '71955555555',
    'carlos.oliveira@email.com',
    'barbeiro123',
    'barbeiro',
    'https://i.pravatar.cc/300?img=11'
),
(
    'b2c3d4e5-a6b7-5c6d-9e0f-1a2b3c4d5e6f',
    'Rafael',
    'Souza',
    '71944444444',
    'rafael.souza@email.com',
    'barbeiro123',
    'barbeiro',
    'https://i.pravatar.cc/300?img=13'
),
(
    'b3c4d5e6-b7a8-6d7e-0f1a-2b3c4d5e6f7a',
    'Lucas',
    'Almeida',
    '71933333333',
    'lucas.almeida@email.com',
    'barbeiro123',
    'barbeiro',
    'https://i.pravatar.cc/300?img=14'
);

-- Inserir Barbearias
INSERT INTO barbearias (id, nome, descricao, endereco, cidade, estado, cep, latitude, longitude, telefone)
VALUES 
(
    'bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d',
    'Barbearia Premium',
    'A melhor barbearia de Salvador com profissionais especializados',
    'Rua da Barra, 100 - Barra',
    'Salvador',
    'BA',
    '40140-000',
    -13.0086,
    -38.5108,
    '7133334444'
),
(
    'bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e',
    'Barbershop Moderna',
    'Estilo e modernidade em um só lugar',
    'Av. Tancredo Neves, 200 - Caminho das Árvores',
    'Salvador',
    'BA',
    '41820-021',
    -12.9817,
    -38.4654,
    '7133335555'
);

-- Vincular Barbeiros às Barbearias
INSERT INTO barbeiros_barbearias (id, barbeiro_id, barbearia_id, proprietario, avaliacao_media, total_avaliacoes)
VALUES 
(
    'bba1b2c3-d4e5-4f5a-8b9c-0d1e2f3a4b5c',
    'b1c2d3e4-f5a6-4b5c-8d9e-0f1a2b3c4d5e',
    'bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d',
    true,
    4.8,
    25
),
(
    'bba2b3c4-d5e6-5a6b-9c0d-1e2f3a4b5c6d',
    'b2c3d4e5-a6b7-5c6d-9e0f-1a2b3c4d5e6f',
    'bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d',
    false,
    4.6,
    18
),
(
    'bba3b4c5-d6e7-6b7c-0d1e-2f3a4b5c6d7e',
    'b3c4d5e6-b7a8-6d7e-0f1a-2b3c4d5e6f7a',
    'bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e',
    true,
    4.9,
    32
);

-- Inserir Fotos das Barbearias
INSERT INTO fotos_barbearias (barbearia_id, url_foto, principal)
VALUES 
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 'https://images.unsplash.com/photo-1585747860715-2ba37e788b70', true),
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 'https://images.unsplash.com/photo-1503951914875-452162b0f3f1', false),
('bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e', 'https://images.unsplash.com/photo-1621605815971-fbc98d665033', true);

-- Inserir Fotos dos Barbeiros
INSERT INTO fotos_barbeiros (barbeiro_barbearia_id, url_foto, principal)
VALUES 
('bba1b2c3-d4e5-4f5a-8b9c-0d1e2f3a4b5c', 'https://images.unsplash.com/photo-1622287162716-f311baa1a2b8', true),
('bba2b3c4-d5e6-5a6b-9c0d-1e2f3a4b5c6d', 'https://images.unsplash.com/photo-1621607512214-68297480165e', true),
('bba3b4c5-d6e7-6b7c-0d1e-2f3a4b5c6d7e', 'https://images.unsplash.com/photo-1605497788044-5a32c7078486', true);

-- Inserir Serviços
INSERT INTO servicos (barbearia_id, nome, descricao, preco, duracao_minutos)
VALUES 
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 'Corte Simples', 'Corte de cabelo tradicional', 35.00, 30),
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 'Corte + Barba', 'Corte de cabelo + design de barba', 55.00, 50),
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 'Barba', 'Design e cuidados com a barba', 25.00, 25),
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 'Corte Premium', 'Corte estilizado com finalização', 70.00, 60),
('bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e', 'Corte Moderno', 'Corte com técnicas modernas', 45.00, 40),
('bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e', 'Corte + Barba Premium', 'Pacote completo de cuidados', 80.00, 70),
('bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e', 'Pigmentação', 'Pigmentação de barba e cabelo', 90.00, 90);

-- Inserir Horários de Funcionamento
INSERT INTO horarios_funcionamento (barbearia_id, dia_semana, horario_abertura, horario_fechamento)
VALUES 
-- Barbearia Premium (Segunda a Sexta)
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 1, '09:00', '19:00'),
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 2, '09:00', '19:00'),
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 3, '09:00', '19:00'),
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 4, '09:00', '19:00'),
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 5, '09:00', '19:00'),
('bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d', 6, '09:00', '17:00'),
-- Barbershop Moderna (Terça a Sábado)
('bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e', 2, '10:00', '20:00'),
('bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e', 3, '10:00', '20:00'),
('bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e', 4, '10:00', '20:00'),
('bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e', 5, '10:00', '20:00'),
('bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e', 6, '10:00', '18:00');

-- Inserir Agendamentos
INSERT INTO agendamentos (cliente_id, barbeiro_id, barbearia_id, servico_id, data_agendamento, horario_inicio, horario_fim, status)
VALUES 
(
    'c1d2e3f4-a5b6-4c5d-8e9f-0a1b2c3d4e5f',
    'b1c2d3e4-f5a6-4b5c-8d9e-0f1a2b3c4d5e',
    'bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d',
    (SELECT id FROM servicos WHERE nome = 'Corte + Barba' LIMIT 1),
    CURRENT_DATE + INTERVAL '2 days',
    '10:00',
    '10:50',
    'agendado'
),
(
    'c2d3e4f5-b6a7-5d6e-9f0a-1b2c3d4e5f6a',
    'b2c3d4e5-a6b7-5c6d-9e0f-1a2b3c4d5e6f',
    'bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d',
    (SELECT id FROM servicos WHERE nome = 'Corte Simples' LIMIT 1),
    CURRENT_DATE + INTERVAL '1 days',
    '14:00',
    '14:30',
    'confirmado'
),
(
    'c3d4e5f6-a7b8-6e7f-0a1b-2c3d4e5f6a7b',
    'b3c4d5e6-b7a8-6d7e-0f1a-2b3c4d5e6f7a',
    'bb2a3b4c-5d6e-5b6c-9d0e-1f2a3b4c5d6e',
    (SELECT id FROM servicos WHERE nome = 'Corte + Barba Premium' LIMIT 1),
    CURRENT_DATE + INTERVAL '3 days',
    '16:00',
    '17:10',
    'agendado'
);

-- Inserir Avaliações de Barbearias
INSERT INTO avaliacoes_barbearias (cliente_id, barbearia_id, nota, comentario)
VALUES 
(
    'c1d2e3f4-a5b6-4c5d-8e9f-0a1b2c3d4e5f',
    'bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d',
    5,
    'Excelente atendimento! Ambiente muito agradável e profissionais qualificados.'
),
(
    'c2d3e4f5-b6a7-5d6e-9f0a-1b2c3d4e5f6a',
    'bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d',
    4,
    'Muito bom! Só o estacionamento que é um pouco complicado.'
);

-- Inserir Avaliações de Barbeiros
INSERT INTO avaliacoes_barbeiros (cliente_id, barbeiro_barbearia_id, nota, comentario)
VALUES 
(
    'c1d2e3f4-a5b6-4c5d-8e9f-0a1b2c3d4e5f',
    'bba1b2c3-d4e5-4f5a-8b9c-0d1e2f3a4b5c',
    5,
    'O Carlos é sensacional! Sempre sai do jeito que peço.'
),
(
    'c2d3e4f5-b6a7-5d6e-9f0a-1b2c3d4e5f6a',
    'bba2b3c4-d5e6-5a6b-9c0d-1e2f3a4b5c6d',
    5,
    'Rafael é super atencioso e caprichoso. Recomendo!'
);

-- Atualizar médias de avaliação
UPDATE barbearias SET 
    avaliacao_media = 4.5,
    total_avaliacoes = 2
WHERE id = 'bb1a2b3c-4d5e-4a5b-8c9d-0e1f2a3b4c5d';