-- =============================================
-- Script de creación de la base de datos
-- Gestión de Usuarios y Pedidos - Arq. Hexagonal
-- =============================================

CREATE DATABASE IF NOT EXISTS crud_usuarios
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE crud_usuarios;

CREATE TABLE IF NOT EXISTS users (
    id          VARCHAR(36)  NOT NULL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    email       VARCHAR(150) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    role        ENUM('ADMIN', 'MEMBER', 'REVIEWER') NOT NULL,
    status      ENUM('ACTIVE', 'INACTIVE', 'PENDING', 'BLOCKED') NOT NULL DEFAULT 'PENDING',
    created_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla de pedidos
CREATE TABLE IF NOT EXISTS pedidos (
    id                   BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    fecha                DATE         NOT NULL,
    fecha_envio          DATE         NULL,
    fecha_entrega        DATE         NULL,
    cliente              VARCHAR(150) NOT NULL,
    proveedor            VARCHAR(150) NOT NULL,
    valor                DECIMAL(15,2) NOT NULL,
    estado               ENUM('Pendiente','Enviado','Entregado','Cancelado') NOT NULL DEFAULT 'Pendiente',
    pais                 VARCHAR(100) NOT NULL,
    departamento         VARCHAR(100) NOT NULL,
    ciudad               VARCHAR(100) NOT NULL,
    nomenclatura_vivienda VARCHAR(255) NOT NULL,
    propina              DECIMAL(15,2) NULL,
    created_at           DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at           DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Usuario administrador inicial
-- email: admin@example.com  |  password: Admin1234!
-- Hash BCrypt generado con cost=12
INSERT IGNORE INTO users (id, name, email, password, role, status)
VALUES (
    '00000000-0000-0000-0000-000000000001',
    'Administrador',
    'admin@example.com',
    '$2a$12$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.',
    'ADMIN',
    'ACTIVE'
);

