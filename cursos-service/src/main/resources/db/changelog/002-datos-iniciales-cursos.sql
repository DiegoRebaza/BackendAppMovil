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

--liquibase formatted sql

--changeset diego:003-receta-leche-asada
-- ---------- CURSO 5 ----------
INSERT INTO cursos (id, titulo, descripcion, duracion, categoria, estado, video_url, autor_email) VALUES
    (5, 'Leche Asada | BRAVO CREM AZUCARADA', 'Preparación tradicional de leche asada endulzada con tagatosa y crema Bravo Crem de Master Martini.', '1 h 15 min', 'Panadería y Pastelería', 'APROBADO', 'https://www.youtube.com/watch?v=-tH8LKMzGN0', 'empresa@test.com');

-- ---------- RECETA 5 ----------
INSERT INTO recetas (id, curso_id, titulo) VALUES
    (5, 5, 'Leche Asada con Tagatosa y Bravo Crem');

INSERT INTO receta_ingredientes (receta_id, orden, ingrediente) VALUES
    (5, 0, 'Base: 2 huevos'),
    (5, 1, 'Base: 50 gramos de tagatosa'),
    (5, 2, 'Base: 1 cucharada de esencia de vainilla'),
    (5, 3, 'Base: 250 cc de Bravo Crem'),
    (5, 4, 'Caramelo: 80 gramos de tagatosa'),
    (5, 5, 'Caramelo: 50 cc de agua fría');

INSERT INTO receta_pasos (receta_id, orden, paso) VALUES
    (5, 0, 'Mezclar los ingredientes de la base de la leche asada.'),
    (5, 1, 'Filtrar la mezcla en un recipiente con un colador.'),
    (5, 2, 'Mezclar el agua y la tagatosa en un sartén pequeño.'),
    (5, 3, 'Calentar la mezcla a fuego lento hasta obtener el color deseado.'),
    (5, 4, 'Dosificar el caramelo en recipientes termorresistentes y esperar a que enfríe.'),
    (5, 5, 'Verter la mezcla de la base y llevar a hornear durante 40 minutos a 180°C.'),
    (5, 6, 'Disfrutar del postre creado con los ingredientes de Master Martini.');    

--liquibase formatted sql

--changeset diego:004-receta-helado-avellana
-- ---------- CURSO 6 ----------
INSERT INTO cursos (id, titulo, descripcion, duracion, categoria, estado, video_url, autor_email) VALUES
    (6, 'Helado Artesanal de Avellana', 'Elaboración de gelato artesanal de avellana utilizando Base Blanca Martini Gelato.', '40 min', 'Heladería', 'APROBADO', 'https://www.youtube.com/watch?v=KhhA9pAJZxA', 'empresa@test.com');

-- ---------- RECETA 6 ----------
INSERT INTO recetas (id, curso_id, titulo) VALUES
    (6, 6, 'Helado Artesanal de Avellana con Base Blanca Martini Gelato');

INSERT INTO receta_ingredientes (receta_id, orden, ingrediente) VALUES
    (6, 0, '1 litro de base blanca'),
    (6, 1, '100 gr de pasta de avellana'),
    (6, 2, '100 gr de brownie'),
    (6, 3, '20 gr de avellana trozada');

INSERT INTO receta_pasos (receta_id, orden, paso) VALUES
    (6, 0, 'Añadir la base blanca y 100 gr de pasta de avellana en un jarro.'),
    (6, 1, 'Mixear con una minipimer o un batidor hasta integrar bien.'),
    (6, 2, 'Colocar en el congelador hasta que consiga la consistencia deseada (3 a 5 horas).'),
    (6, 3, 'Servir el helado y decorar a gusto con el brownie y la avellana trozada.');

--liquibase formatted sql

--changeset diego:005-receta-pudin-chia
-- ---------- CURSO 7 ----------
INSERT INTO cursos (id, titulo, descripcion, duracion, categoria, estado, video_url, autor_email) VALUES
    (7, 'Pudín de Chía con Orasi Coco', 'Preparación saludable de pudín de chía y cacao elaborado con bebida vegetal Orasi Coco.', '40 min', 'Postres', 'APROBADO', 'https://www.youtube.com/watch?v=8n7kAGbS5uE', 'empresa@test.com');

-- ---------- RECETA 7 ----------
INSERT INTO recetas (id, curso_id, titulo) VALUES
    (7, 7, 'Pudín de Chía y Cacao con Orasi Coco');

INSERT INTO receta_ingredientes (receta_id, orden, ingrediente) VALUES
    (7, 0, '3 cucharadas de chía (45 gr)'),
    (7, 1, '1 cucharada de cacao (15 gr)'),
    (7, 2, 'Endulzante a gusto'),
    (7, 3, '1 taza y media de Orasi Coco (300 gr)');

INSERT INTO receta_pasos (receta_id, orden, paso) VALUES
    (7, 0, 'Verter Orasi Coco en un recipiente.'),
    (7, 1, 'Agregar la chía, el cacao y el endulzante.'),
    (7, 2, 'Batir hasta mezclar bien todos los ingredientes.'),
    (7, 3, 'Refrigerar por 5 horas antes de servir.');    

--liquibase formatted sql

--changeset diego:006-receta-frutti-di-mare
-- ---------- CURSO 8 ----------
INSERT INTO cursos (id, titulo, descripcion, duracion, categoria, estado, video_url, autor_email) VALUES
    (8, 'Fetuccini Frutti di Mare con Bravo Crem', 'Preparación gastronómica de pasta fetuccini con mariscos, camarones y salsa cremosa elaborada con Bravo Crem.', '40 min', 'Food Service', 'APROBADO', 'https://www.youtube.com/watch?v=Mxy3SInyk8Y', 'empresa@test.com');

-- ---------- RECETA 8 ----------
INSERT INTO recetas (id, curso_id, titulo) VALUES
    (8, 8, 'Fetuccini Frutti di Mare con Bravo Crem');

INSERT INTO receta_ingredientes (receta_id, orden, ingrediente) VALUES
    (8, 0, 'Pasta fetuccini (200 gr)'),
    (8, 1, 'Mariscos cocidos (400 gr)'),
    (8, 2, 'Camarones (200 gr)'),
    (8, 3, 'Caldo de mariscos (200 cc)'),
    (8, 4, 'Aceite de oliva'),
    (8, 5, 'Cilantro'),
    (8, 6, 'Sal'),
    (8, 7, 'Pimienta'),
    (8, 8, 'Bravo Crem (400 gr)');

INSERT INTO receta_pasos (receta_id, orden, paso) VALUES
    (8, 0, 'Cocina la pasta en agua hirviendo y revuelve.'),
    (8, 1, 'Pon un poco de aceite en un sartén y agrega ajo.'),
    (8, 2, 'Saltea los mariscos cocidos y los camarones.'),
    (8, 3, 'Agrega un poco de caldo de mariscos.'),
    (8, 4, 'Incorpora Bravo Crem.'),
    (8, 5, 'Condimenta con sal y pimienta.'),
    (8, 6, 'Añade la pasta y el cilantro mezclando todo.');

--liquibase formatted sql

--changeset diego:007-receta-fetuccini-setas
-- ---------- CURSO 9 ----------
INSERT INTO cursos (id, titulo, descripcion, duracion, categoria, estado, video_url, autor_email) VALUES
    (9, 'Fetuccini con Setas y Orasì Bio', 'Preparación de pasta fetuccini con setas salteadas y salsa cremosa elaborada con bebida vegetal Orasì Bio Avena.', '40 min', 'Food Service', 'APROBADO', 'https://www.youtube.com/watch?v=9jJvCFPKSss', 'empresa@test.com');

-- ---------- RECETA 9 ----------
INSERT INTO recetas (id, curso_id, titulo) VALUES
    (9, 9, 'Fetuccini con Setas y Orasì Bio Organic');

INSERT INTO receta_ingredientes (receta_id, orden, ingrediente) VALUES
    (9, 0, 'Pasta fetuccini (120 gr)'),
    (9, 1, 'Setas (150 gr)'),
    (9, 2, 'Harina blanca (50 gr)'),
    (9, 3, 'Aceite (100 gr)'),
    (9, 4, 'Sal'),
    (9, 5, 'Pimienta'),
    (9, 6, 'Orasì Bio (300 gr)');

INSERT INTO receta_pasos (receta_id, orden, paso) VALUES
    (9, 0, 'Cocina la pasta en agua hirviendo y revuelve.'),
    (9, 1, 'Agrega las setas y los aliños para luego saltear.'),
    (9, 2, 'Vierte el aceite y la harina en una cacerola.'),
    (9, 3, 'Añade Orasì Bio Avena.'),
    (9, 4, 'Agrega algo de aliño y revuelve hasta obtener consistencia.'),
    (9, 5, 'Vierte la mezcla sobre las setas.'),
    (9, 6, 'Añade la pasta y combínalas para luego servir.');    