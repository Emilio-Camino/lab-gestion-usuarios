CREATE DATABASE IF NOT EXISTS gestion_usuarios;
USE gestion_usuarios;

CREATE TABLE IF NOT EXISTS personas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cedula VARCHAR(10) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL
);

INSERT INTO personas (cedula, nombre, apellido) values
('1234567890', 'Juan', 'Perez'),
('0987654321', 'Maria', 'Gomez'),
('1122334455', 'Carlos', 'Lopez'),
('5566778899', 'Ana', 'Martinez'),
('6677889900', 'Luis', 'Rodriguez');