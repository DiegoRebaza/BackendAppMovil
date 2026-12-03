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

