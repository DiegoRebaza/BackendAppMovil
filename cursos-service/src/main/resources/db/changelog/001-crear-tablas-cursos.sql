--liquibase formatted sql

--changeset diego:001-crear-tablas-cursos
DROP TABLE IF EXISTS receta_ingredientes;
DROP TABLE IF EXISTS receta_pasos;
DROP TABLE IF EXISTS recetas;
DROP TABLE IF EXISTS cursos;

CREATE TABLE cursos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    titulo VARCHAR(255),
    descripcion VARCHAR(1000),
    duracion VARCHAR(50),
    categoria VARCHAR(100),
    estado VARCHAR(20),
    video_url VARCHAR(255),
    autor_email VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE recetas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    curso_id BIGINT,
    titulo VARCHAR(255),
    PRIMARY KEY (id),
    UNIQUE (curso_id)
);

CREATE TABLE receta_ingredientes (
    receta_id BIGINT NOT NULL,
    orden INT NOT NULL,
    ingrediente VARCHAR(255),
    PRIMARY KEY (receta_id, orden),
    CONSTRAINT fk_ingredientes_receta FOREIGN KEY (receta_id) REFERENCES recetas (id) ON DELETE CASCADE
);

CREATE TABLE receta_pasos (
    receta_id BIGINT NOT NULL,
    orden INT NOT NULL,
    paso VARCHAR(1000),
    PRIMARY KEY (receta_id, orden),
    CONSTRAINT fk_pasos_receta FOREIGN KEY (receta_id) REFERENCES recetas (id) ON DELETE CASCADE
);