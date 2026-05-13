CREATE TABLE clientes (
    id_cli BIGINT AUTO_INCREMENT PRIMARY KEY,
    rut_cli VARCHAR(12) NOT NULL UNIQUE,
    nombre_cli VARCHAR(100) NOT NULL,
    apellido_cli VARCHAR(100) NOT NULL,
    fecha_registro DATE NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    correo VARCHAR(150) NOT NULL UNIQUE,
    telefono VARCHAR(20) NOT NULL
);