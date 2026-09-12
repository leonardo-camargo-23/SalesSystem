-- =========================================================
-- Sales System
-- Esquema de Base de Datos
-- SQLite
--
-- Descripción:
-- Estructura de la base de datos para la aplicación Sales System.
-- Este script solo crea los objetos de la base de datos.
-- Los datos iniciales se almacenan aparte en seed.sql.
-- =========================================================

PRAGMA foreign_keys = ON;

-- =========================================================
-- TABLA: categories
--
-- Almacena todas las categorías de productos disponibles
-- en el sistema.
-- =========================================================

CREATE TABLE IF NOT EXISTS categories
(
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    name        TEXT NOT NULL UNIQUE,
    description TEXT,
    color       TEXT,
    status      TEXT NOT NULL DEFAULT 'Activa' CHECK (status IN ('Activa', 'Inactiva'))
);

-- =========================================================
-- TABLA: brands
--
-- Almacena las marcas de los productos, normalizadas para
-- evitar inconsistencias de escritura (mayúsculas, espacios,
-- variaciones del mismo nombre).
-- =========================================================

CREATE TABLE IF NOT EXISTS brands
(
    id   INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL UNIQUE
);

-- =========================================================
-- TABLA: suppliers
--
-- Almacena los proveedores de los lotes, normalizados para
-- evitar inconsistencias de escritura entre lotes del mismo
-- proveedor.
-- =========================================================

CREATE TABLE IF NOT EXISTS suppliers
(
    id   INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL UNIQUE
);

-- =========================================================
-- TABLA: lots
--
-- Almacena cada lote de ropa de segunda comprado al bulto.
-- Los productos pueden relacionarse opcionalmente con el
-- lote del cual provienen.
-- =========================================================

CREATE TABLE IF NOT EXISTS lots
(
    id            INTEGER PRIMARY KEY AUTOINCREMENT,
    name          TEXT NOT NULL,
    purchase_date TEXT NOT NULL,
    total_cost    REAL NOT NULL CHECK (total_cost >= 0),
    supplier_id   INTEGER,
    description   TEXT,
    status        TEXT NOT NULL DEFAULT 'Activa' CHECK (status IN ('Activa', 'Cerrada')),
    FOREIGN KEY (supplier_id) REFERENCES suppliers (id) ON UPDATE CASCADE ON DELETE SET NULL
);

-- =========================================================
-- TABLA: products
--
-- Almacena todos los productos disponibles en el inventario.
-- =========================================================

CREATE TABLE IF NOT EXISTS products
(
    code           INTEGER PRIMARY KEY AUTOINCREMENT,
    name           TEXT    NOT NULL,
    brand_id       INTEGER,
    category_id    INTEGER NOT NULL,
    lot_id         INTEGER,
    status         TEXT    NOT NULL DEFAULT 'Activo' CHECK (status IN ('Activo', 'Inactivo')),
    purchase_price REAL    NOT NULL CHECK (purchase_price >= 0),
    sale_price     REAL    NOT NULL CHECK (sale_price >= 0),
    entry_date     TEXT    NOT NULL,
    current_stock  INTEGER NOT NULL CHECK (current_stock >= 0),
    minimum_stock  INTEGER NOT NULL CHECK (minimum_stock >= 0),
    image_path     TEXT,
    description    TEXT,
    FOREIGN KEY (brand_id) REFERENCES brands (id) ON UPDATE CASCADE ON DELETE SET NULL,
    FOREIGN KEY (category_id) REFERENCES categories (id) ON UPDATE CASCADE ON DELETE RESTRICT,
    FOREIGN KEY (lot_id) REFERENCES lots (id) ON UPDATE CASCADE ON DELETE SET NULL
);

-- =========================================================
-- TABLA: users
--
-- Almacena todos los usuarios del sistema.
-- =========================================================

CREATE TABLE IF NOT EXISTS users
(
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password TEXT NOT NULL,
    role     TEXT NOT NULL CHECK (role IN ('Administrador', 'Empleado')),
    status   TEXT NOT NULL CHECK (status IN ('Activo', 'Inactivo'))
);

-- =========================================================
-- TABLA: sales
--
-- Almacena la información general de cada venta realizada.
-- =========================================================

CREATE TABLE IF NOT EXISTS sales
(
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    invoice_number  TEXT    NOT NULL UNIQUE,
    date            TEXT    NOT NULL,
    customer        TEXT    NOT NULL,
    seller_id       INTEGER NOT NULL,
    subtotal        REAL    NOT NULL CHECK (subtotal >= 0),
    iva             REAL    NOT NULL CHECK (iva >= 0),
    discount        REAL    NOT NULL CHECK (discount >= 0),
    total           REAL    NOT NULL CHECK (total >= 0),
    payment_method  TEXT    NOT NULL CHECK (payment_method IN ('Efectivo', 'Transferencia')),
    amount_received REAL    NOT NULL CHECK (amount_received >= 0),
    change_amount   REAL    NOT NULL CHECK (change_amount >= 0),
    FOREIGN KEY (seller_id) REFERENCES users (id) ON UPDATE CASCADE
);

-- =========================================================
-- TABLA: sale_details
--
-- Almacena cada producto perteneciente a una venta.
--
-- Se conserva información histórica como el nombre y precio
-- del producto para evitar cambios si el producto se modifica
-- posteriormente.
-- =========================================================

CREATE TABLE IF NOT EXISTS sale_details
(
    id           INTEGER PRIMARY KEY AUTOINCREMENT,
    sale_id      INTEGER NOT NULL,
    product_code INTEGER NOT NULL,
    product_name TEXT    NOT NULL,
    unit_price   REAL    NOT NULL CHECK (unit_price >= 0),
    quantity     INTEGER NOT NULL CHECK (quantity > 0),
    subtotal     REAL    NOT NULL CHECK (subtotal >= 0),
    FOREIGN KEY (sale_id) REFERENCES sales (id) ON DELETE CASCADE,
    FOREIGN KEY (product_code) REFERENCES products (code) ON UPDATE CASCADE
);

-- =========================================================
-- ÍNDICES
--
-- Mejoran el rendimiento de las consultas en llaves foráneas
-- de uso frecuente y columnas comúnmente filtradas o buscadas.
-- =========================================================

CREATE INDEX IF NOT EXISTS idx_products_category ON products (category_id);
CREATE INDEX IF NOT EXISTS idx_products_brand ON products (brand_id);
CREATE INDEX IF NOT EXISTS idx_products_lot ON products (lot_id);
CREATE INDEX IF NOT EXISTS idx_products_name ON products (name);
CREATE INDEX IF NOT EXISTS idx_sale_details_sale ON sale_details (sale_id);
CREATE INDEX IF NOT EXISTS idx_sale_details_product ON sale_details (product_code);
CREATE INDEX IF NOT EXISTS idx_sales_date ON sales (date);
CREATE INDEX IF NOT EXISTS idx_sales_seller ON sales (seller_id);
CREATE INDEX IF NOT EXISTS idx_lots_supplier ON lots (supplier_id);

-- =========================================================
-- FIN DEL ESQUEMA
-- =========================================================