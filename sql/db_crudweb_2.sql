-- =====================================================================
-- GA7-220501096-AA2-EV02 - CRUD Web (Servlets + JSP + JDBC)
-- Script simplificado a partir de: modelo_relacional_credito_mysql_v4.sql
--
-- Tablas conservadas : auth_usuario, cliente, solicitud
-- Ajustes respecto al modelo v4 (ver modulos_software_codificados.tex):
--   1. Se eliminan las llaves foraneas (FOREIGN KEY) y las tablas,
--      triggers y vista que dependian de otras tablas.
--   2. Se eliminan columnas para simplificar el CRUD (ver documento).
--   3. solicitud.estado es VARCHAR(30) (ya no existe estado_solicitud).
--   4. id_usuario (cliente) e id_cliente (solicitud) quedan como
--      referencias logicas; la integridad se valida desde la aplicacion.
-- Requiere MySQL 8.0+.
-- =====================================================================

CREATE DATABASE IF NOT EXISTS db_crudweb_2
  CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE db_crudweb_2;

DROP TABLE IF EXISTS solicitud;
DROP TABLE IF EXISTS cliente;
DROP TABLE IF EXISTS auth_usuario;

-- ---------------------------------------------------------------------
-- auth_usuario
-- ---------------------------------------------------------------------
CREATE TABLE auth_usuario (
  id_usuario      BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  correo          VARCHAR(320)    NOT NULL,
  clave			  VARCHAR(100)    NOT NULL,
  fecha_creacion  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id_usuario),
  UNIQUE KEY uk_auth_usuario_correo (correo)
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- cliente  (id_usuario: referencia logica a auth_usuario, sin FK)
-- ---------------------------------------------------------------------
CREATE TABLE cliente (
  id_cliente                  BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  id_usuario                  BIGINT UNSIGNED NOT NULL,
  tipo_documento_identidad    VARCHAR(20)     NOT NULL,
  numero_documento_identidad  VARCHAR(30)     NOT NULL,
  nombres                     VARCHAR(100)    NOT NULL,
  apellidos                   VARCHAR(100)    NOT NULL,
  telefono                    VARCHAR(20)     NULL,
  correo_contacto             VARCHAR(320)    NULL,

  PRIMARY KEY (id_cliente),
  UNIQUE KEY uk_cliente_documento        (numero_documento_identidad),
  UNIQUE KEY uk_cliente_usuario          (id_usuario)
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- solicitud  (id_cliente: referencia logica a cliente, sin FK)
-- ---------------------------------------------------------------------
CREATE TABLE solicitud (
  id_solicitud                    BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  id_cliente                      BIGINT UNSIGNED NOT NULL,
  estado                          VARCHAR(30)     NOT NULL DEFAULT 'RECIBIDA',
  numero_radicado                 VARCHAR(30)     NULL,
  
  
  fecha_creacion                  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id_solicitud),
  UNIQUE KEY uk_solicitud_radicado (numero_radicado),
  KEY ix_solicitud_cliente (id_cliente),

  CONSTRAINT chk_solicitud_numero_radicado
    CHECK (numero_radicado IS NULL OR LENGTH(numero_radicado) > 0)
) ENGINE=InnoDB;

