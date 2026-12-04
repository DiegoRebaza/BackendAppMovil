--liquibase formatted sql

--changeset diego:001-crear-tablas-usuarios

DROP TABLE IF EXISTS usuarios;

CREATE TABLE usuarios (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL DEFAULT 'USUARIO',
    codigo_recuperacion VARCHAR(20),
    codigo_expira DATETIME,
    PRIMARY KEY (id),
    UNIQUE (email)
);

--liquibase formatted sql

--changeset diego:002-crear-tabla-empresas

CREATE TABLE empresas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    usuario_id BIGINT NOT NULL,
    rut_empresa VARCHAR(12) NOT NULL,
    razon_social VARCHAR(255) NOT NULL,
    nombre_fantasia VARCHAR(255) NULL,
    giro VARCHAR(255) NOT NULL,
    direccion VARCHAR(255) NOT NULL,
    comuna VARCHAR(100) NOT NULL,
    ciudad VARCHAR(100) NOT NULL,
    region VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    tipo_negocio VARCHAR(30) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE (usuario_id),
    UNIQUE (rut_empresa),
    CONSTRAINT fk_empresas_usuario
        FOREIGN KEY (usuario_id) REFERENCES usuarios (id)
        ON DELETE CASCADE,
    CONSTRAINT chk_empresas_tipo_negocio
        CHECK (tipo_negocio IN ('PANADERIA_PASTELERIA', 'GELATERIA', 'FOOD_SERVICE', 'RETAIL'))
);

--rollback DROP TABLE empresas;