--liquibase formatted sql

--changeset diego:002-datos-iniciales-usuarios 
INSERT INTO usuarios (nombre, email, password_hash, rol) VALUES
    ('Administrador', 'admin@mastermartini.com', '$2a$10$9bZZrXVGNqVIauznviVyh.wkyhWypDvWEHj2QkJ4dlMgXNovtCPDe', 'ADMIN'),
    ('Moderador', 'moderador@mastermartini.com', '$2a$10$9bZZrXVGNqVIauznviVyh.wkyhWypDvWEHj2QkJ4dlMgXNovtCPDe', 'MODERADOR'),
    ('Master Martini', 'empresa@mastermartini.com', '$2a$10$9bZZrXVGNqVIauznviVyh.wkyhWypDvWEHj2QkJ4dlMgXNovtCPDe', 'EMPRESA'),
    ('Antonia Jara', 'antonia@mastermartini.com', '$2a$10$9bZZrXVGNqVIauznviVyh.wkyhWypDvWEHj2QkJ4dlMgXNovtCPDe', 'USUARIO');