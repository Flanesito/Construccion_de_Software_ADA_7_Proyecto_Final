CREATE DATABASE IF NOT EXISTS cine_db;
USE cine_db;

CREATE TABLE peliculas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    precio_boleto DECIMAL(8,2) NOT NULL,
    ruta_imagen VARCHAR(150) NOT NULL
);

CREATE TABLE productos_dulceria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL,
    descripcion VARCHAR(150) NOT NULL,
    precio DECIMAL(8,2) NOT NULL
);

CREATE TABLE asientos_reservados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_pelicula INT NOT NULL,
    codigo_asiento VARCHAR(5) NOT NULL,
    UNIQUE (id_pelicula, codigo_asiento),
    FOREIGN KEY (id_pelicula) REFERENCES peliculas(id)
);

CREATE TABLE ventas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente VARCHAR(100) NOT NULL,
    fecha_hora DATETIME DEFAULT CURRENT_TIMESTAMP,
    detalle TEXT NOT NULL,
    total DECIMAL(10,2) NOT NULL
);

INSERT INTO peliculas (titulo, precio_boleto, ruta_imagen) VALUES
('Avengers Doomsday', 85.00, 'resources/img/avengers.jpg'),
('Los Juegos del Hambre', 80.00, 'resources/img/juegos_hambre.jpg'),
('Focker In-Law', 75.00, 'resources/img/focker.jpg'),
('La Venganza del Charro Negro', 70.00, 'resources/img/charro_negro.jpg'),
('Godzilla Minus Cero', 85.00, 'resources/img/godzilla.jpg');

INSERT INTO productos_dulceria (nombre, descripcion, precio) VALUES
('Combo Individual', 'Palomitas medianas + Refresco mediano', 110.00),
('Combo Pareja', 'Palomitas grandes + 2 Refrescos grandes', 185.00),
('Nachos con Queso', 'Porcion clasica con jalapenos', 75.00),
('Hot Dog', 'Hot dog clasico de cine', 65.00);