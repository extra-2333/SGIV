SET NAMES utf8mb4;

DROP DATABASE IF EXISTS sgiv;
CREATE DATABASE sgiv CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE sgiv;

CREATE TABLE categoria (
    codCategoria INT AUTO_INCREMENT PRIMARY KEY,
    nombreCategoria VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE producto (
    codProducto INT AUTO_INCREMENT PRIMARY KEY,
    nombreProducto VARCHAR(200) NOT NULL,
    descripcion TEXT,
    precioProducto DECIMAL(10,2) NOT NULL CHECK (precioProducto >= 0),
    estadoProducto TINYINT(1) NOT NULL DEFAULT 1,
    codCategoria INT NOT NULL,
    CONSTRAINT fk_producto_categoria FOREIGN KEY (codCategoria) REFERENCES categoria (codCategoria)
);

INSERT INTO categoria (nombreCategoria) VALUES ('Bebidas'), ('Snacks'), ('Dulces'), ('Café');

INSERT INTO producto (nombreProducto, descripcion, precioProducto, estadoProducto, codCategoria) VALUES
('Agua mineral 600 ml', 'Agua mineral sin gas', 1200.00, 1, 1),
('Chips clásicas', 'Papas fritas clásicas', 2800.00, 1, 2),
('Café premium 250 g', 'Café molido de tueste medio', 12900.00, 1, 4);
