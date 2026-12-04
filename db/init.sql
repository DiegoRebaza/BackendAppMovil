CREATE DATABASE IF NOT EXISTS martini_usuarios CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS martini_cursos CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS martini_productos CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
GRANT ALL PRIVILEGES ON martini_usuarios.* TO 'martini'@'%';
GRANT ALL PRIVILEGES ON martini_cursos.* TO 'martini'@'%';
GRANT ALL PRIVILEGES ON martini_productos.* TO 'martini'@'%';
FLUSH PRIVILEGES;