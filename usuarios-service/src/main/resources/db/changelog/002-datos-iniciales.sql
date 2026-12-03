--liquibase formatted sql

--changeset diego:002-datos-iniciales-usuarios 
INSERT INTO usuarios (nombre, email, password_hash, rol) VALUES
    ('Administrador', 'admin@test.com', 'REEMPLAZAR_HASH_BCRYPT', 'ADMIN'),
    ('Moderador', 'moderador@test.com', 'REEMPLAZAR_HASH_BCRYPT', 'MODERADOR'),
    ('Master Martini', 'empresa@test.com', 'REEMPLAZAR_HASH_BCRYPT', 'EMPRESA'),
    ('Antonia Jara', 'antonia@test.com', 'REEMPLAZAR_HASH_BCRYPT', 'USUARIO');