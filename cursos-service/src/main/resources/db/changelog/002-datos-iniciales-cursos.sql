--liquibase formatted sql


--changeset diego:002-datos-iniciales-cursos
-- ---------- CURSOS ----------
INSERT INTO cursos (id, titulo, descripcion, duracion, categoria, estado, video_url, autor_email) VALUES
    (1, 'Pastelería de Vitrina', 'Técnicas de pastelería con crema Master Martini.', '10 min', 'Panadería y Pastelería', 'APROBADO', 'https://youtu.be/REEMPLAZAR_ID', 'empresa@test.com'),
    (2, 'Bases de Helado Artesanal', 'Técnicas de elaboración de gelato italiano.', '20 min', 'Heladería', 'APROBADO', 'https://youtu.be/REEMPLAZAR_ID', 'empresa@test.com');
-- ... cursos 3 (Food Service) y 4 (Retail) con el mismo formato

-- ---------- RECETA 1 ----------
INSERT INTO recetas (id, curso_id, titulo) VALUES
    (1, 1, 'Pastelería de Vitrina');

INSERT INTO receta_ingredientes (receta_id, orden, ingrediente) VALUES
    (1, 0, '500g de Crema Master Martini'),
    (1, 1, '200g de Azúcar'),
    (1, 2, '1 Bizcocho base');

INSERT INTO receta_pasos (receta_id, orden, paso) VALUES
    (1, 0, 'Batir la crema Master Martini a punto nieve.'),
    (1, 1, 'Cortar el bizcocho en 3 capas.'),
    (1, 2, 'Rellenar, cubrir y decorar con frutos rojos frescos.');