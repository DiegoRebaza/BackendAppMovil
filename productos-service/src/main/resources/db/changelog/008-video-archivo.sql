--liquibase formatted sql

--changeset diego:008-video-archivo
ALTER TABLE cursos
    ADD COLUMN tipo_video VARCHAR(20) NOT NULL DEFAULT 'YOUTUBE',
    ADD COLUMN archivo_video VARCHAR(255) NULL;
