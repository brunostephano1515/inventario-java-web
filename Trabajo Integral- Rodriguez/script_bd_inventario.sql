-- ============================================================
-- Script de Base de Datos: Sistema de Inventario TecnoStock
-- Motor: SQL Server
-- ============================================================

CREATE DATABASE BD_INVENTARIO;
GO

USE BD_INVENTARIO;
GO

-- Tabla Sucursal (no tiene relaciones con otras tablas)
CREATE TABLE Sucursal (
    idSucursal  INT IDENTITY(1,1) PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    direccion   VARCHAR(150) NOT NULL,
    telefono    VARCHAR(15)  NOT NULL,
    estado      VARCHAR(20)  NOT NULL
);
GO

-- Tabla Categoria
CREATE TABLE Categoria (
    idCategoria INT IDENTITY(1,1) PRIMARY KEY,
    nombre      VARCHAR(80)  NOT NULL,
    descripcion VARCHAR(200) NULL
);
GO

-- Tabla Producto (muchos productos pertenecen a una categoría)
CREATE TABLE Producto (
    idProducto  INT IDENTITY(1,1) PRIMARY KEY,
    nombre      VARCHAR(100)   NOT NULL,
    precio      DECIMAL(10,2)  NOT NULL,
    stock       INT            NOT NULL,
    idCategoria INT            NOT NULL,
    CONSTRAINT FK_Producto_Categoria FOREIGN KEY (idCategoria)
        REFERENCES Categoria(idCategoria)
);
GO

-- ============================================================
-- Datos de prueba
-- ============================================================

INSERT INTO Sucursal (nombre, direccion, telefono, estado) VALUES
('Sucursal San Isidro', 'Av. Javier Prado 123', '014567890', 'Activo'),
('Sucursal Miraflores', 'Av. Larco 456', '014567891', 'Activo'),
('Sucursal Comas', 'Av. Tupac Amaru 789', '014567892', 'Inactivo');
GO

INSERT INTO Categoria (nombre, descripcion) VALUES
('Laptops', 'Computadoras portátiles'),
('Periféricos', 'Mouse, teclados, audífonos'),
('Almacenamiento', 'Discos duros y memorias USB');
GO

INSERT INTO Producto (nombre, precio, stock, idCategoria) VALUES
('Laptop Lenovo ThinkPad', 3200.00, 15, 1),
('Mouse Inalámbrico Logitech', 45.90, 50, 2),
('Memoria USB 64GB', 25.50, 100, 3);
GO
