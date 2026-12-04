--liquibase formatted sql

--changeset diego:002-datos-iniciales-productos

INSERT INTO productos (nombre, categoria, subcategoria, formato, descripcion, precio, stock, activo) VALUES
    -- Margarinas & Mantecas
    ('Gran Master Hoja', 'Margarinas y Mantecas', 'Margarinas Hoja', '20 x 1 kg', 'Margarina de gran rendimiento para hojaldres', 45900.00, 50, TRUE),
    ('Gioia Gold', 'Margarinas y Mantecas', 'Margarinas Horneo', '8 x 2,5 kg', 'Margarina especial para horneo de alta estabilidad', 48500.00, 40, TRUE),
    ('Vitabake Plus Unigra', 'Margarinas y Mantecas', 'Mantecas', '20 x 1 kg', 'Manteca vegetal de alto rendimiento', 42000.00, 35, TRUE),

    -- Cremas
    ('Bravo Crem', 'Cremas', 'Cremas Reposteras', '12 x 1 L', 'Crema vegetal repostera de excelente estabilidad y sabor', 32900.00, 60, TRUE),
    ('Decor Up', 'Cremas', 'Cremas Reposteras', '12 x 1 L', 'Crema vegetal ideal para decoración y rellenos', 34500.00, 55, TRUE),
    ('Master Gourmet', 'Cremas', 'Cremas Cocina', '12 x 1 L', 'Crema vegetal especial para preparaciones culinarias', 31000.00, 30, TRUE),

    -- Chocolates
    ('Caravella Dark', 'Chocolates', 'Sucedáneo', '12 x 1 kg', 'Chocolate sucedáneo dark para coberturas y moldeo', 49900.00, 45, TRUE),
    ('Caribe Leche', 'Chocolates', 'Discos Sucedáneo', '1 x 20 kg', 'Discos de chocolate sucedáneo sabor leche', 68000.00, 25, TRUE),
    ('Ariba Dark 72%', 'Chocolates', 'Puro', '6 x 650 gr', 'Chocolate puro italiano 72% cacao', 54000.00, 30, TRUE),
    ('Ariba Zero Latte', 'Chocolates', 'Discos Puro', '1 x 10 kg', 'Chocolate puro vegano sin leche en discos', 79900.00, 20, TRUE),

    -- Rellenos
    ('Caravella Avellana TR', 'Rellenos', 'Filling / Brillos', '1 x 13 kg', 'Crema de avellanas lista para rellenar y untar', 64500.00, 20, TRUE),
    ('Amanda Manjar Repostero', 'Rellenos', 'Filling / Brillos', '1 x 12 kg', 'Manjar repostero de alta firmeza para horneo', 28900.00, 45, TRUE),
    ('Brillo Gel Neutro', 'Rellenos', 'Filling / Brillos', '1 x 4 kg', 'Gel neutro en frío para brillo de frutas y tortas', 15900.00, 40, TRUE),

    -- Premezclas & Insumos
    ('Bizcocho Vainilla', 'Premezclas e Insumos', 'Premezclas Pastelería', '1 x 10 kg', 'Premezcla completa para bizcochos esponjosos de vainilla', 24900.00, 50, TRUE),
    ('Brownie', 'Premezclas e Insumos', 'Premezclas Pastelería', '1 x 10 kg', 'Premezcla para brownie húmedo de chocolate', 29500.00, 35, TRUE),
    ('Hallulla Mantequilla', 'Premezclas e Insumos', 'Premezclas Panadería', '1 x 10 kg', 'Premezcla panadera para hallullas con sabor a mantequilla', 19900.00, 60, TRUE),
    ('Delipan Levadura', 'Premezclas e Insumos', 'Insumos', '20 x 500 gr', 'Levadura seca instantánea para panadería y bollería', 36000.00, 40, TRUE),

    -- Bollería Congelada & Aceites
    ('Croissant Casa Giani Paris Ferm', 'Bollería Congelada', 'Croissants', '3 x 60 unid', 'Croissant francés congelado listo para fermentar y hornear', 58000.00, 25, TRUE),
    ('Donut Casa Giani Azucarada', 'Bollería Congelada', 'Donut / Berlines', '1 x 40 unid', 'Donut congelada lista para descongelar y servir', 22500.00, 30, TRUE),
    ('Top Frit Maravilla', 'Aceites', 'Frituras', '4 x 5 L', 'Aceite de maravilla de alto rendimiento para frituras', 38900.00, 40, TRUE);