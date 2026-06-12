-- ─────────────────────────────────────────────────────────────────────────────
-- ValleTech - Script de inicialización de base de datos
-- ─────────────────────────────────────────────────────────────────────────────

CREATE DATABASE IF NOT EXISTS sistemalogin;
USE sistemalogin;

-- ── Tabla usuarios ────────────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS usuarios (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

-- ── Tabla productos ───────────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS productos (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    nombre    VARCHAR(100)   NOT NULL,
    categoria VARCHAR(80)    NOT NULL,
    precio    DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    stock     INT            NOT NULL DEFAULT 0
);

-- ── Datos de prueba: usuarios ─────────────────────────────────────────────────
INSERT INTO usuarios (username, password) VALUES
    ('admin', 'admin123'),
    ('usuario', '1234');

-- ── Datos de prueba: productos ────────────────────────────────────────────────
INSERT INTO productos (nombre, categoria, precio, stock) VALUES
    ('Laptop Dell Inspiron',  'Computadoras',  2500.00, 10),
    ('Mouse Logitech MX3',    'Periféricos',     85.00, 50),
    ('Teclado Mecánico K8',   'Periféricos',    150.00, 30),
    ('Monitor LG 27"',        'Monitores',      750.00, 15),
    ('Memoria RAM 16GB DDR5', 'Componentes',    180.00, 25),
    ('SSD 1TB Samsung',       'Almacenamiento', 220.00, 20),
    ('Webcam HD 1080p',       'Periféricos',     95.00, 40),
    ('Silla Gamer ProX',      'Mobiliario',     480.00,  8);
