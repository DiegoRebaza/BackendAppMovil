--liquibase formatted sql

--changeset diego:002-datos-iniciales-usuarios 
INSERT INTO usuarios (nombre, email, password_hash, rol) VALUES
    ('Administrador', 'admin@mastermartini.com', '$2a$10$9bZZrXVGNqVIauznviVyh.wkyhWypDvWEHj2QkJ4dlMgXNovtCPDe', 'ADMIN'),
    ('Moderador', 'moderador@mastermartini.com', '$2a$10$9bZZrXVGNqVIauznviVyh.wkyhWypDvWEHj2QkJ4dlMgXNovtCPDe', 'MODERADOR'),
    ('Master Martini', 'empresa@mastermartini.com', '$2a$10$9bZZrXVGNqVIauznviVyh.wkyhWypDvWEHj2QkJ4dlMgXNovtCPDe', 'EMPRESA'),
    ('Antonia Jara', 'antonia@mastermartini.com', '$2a$10$9bZZrXVGNqVIauznviVyh.wkyhWypDvWEHj2QkJ4dlMgXNovtCPDe', 'USUARIO');


INSERT INTO usuarios (nombre, email, password_hash, rol)
VALUES ('Panadería Demo', 'demo@empresa-ficticia.cl', '$2a$10$hashDeEjemplo', 'USUARIO');

INSERT INTO empresas (
    usuario_id, rut_empresa, razon_social, nombre_fantasia, giro,
    direccion, comuna, ciudad, region, telefono, tipo_negocio
) VALUES (
    LAST_INSERT_ID(), '76123456-7', 'Panadería Demo SpA', 'La Espiga Demo',
    'Elaboración y venta de pan y pastelería',
    'Calle Ficticia 123', 'Santiago', 'Santiago', 'Región Metropolitana',
    '+56912345678', 'PANADERIA_PASTELERIA'
);    