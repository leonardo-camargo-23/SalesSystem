-- =========================================================
-- Sales System
-- Database Schema
-- SQLite
--
-- Description:
-- Database structure for the Sales System application.
-- This script only creates the database objects.
-- Initial data is stored separately in seed.sql.
-- =========================================================

PRAGMA foreign_keys =ON;

-- =========================================================
-- TABLE: categories
--
-- Stores all product categories available in the system.
-- =========================================================

CREATE TABLE IF NOT EXISTS categories (

    id INTEGER PRIMARY KEY AUTOINCREMENT,

    name TEXT NOT NULL UNIQUE,

    description TEXT,

    color TEXT,

    status TEXT NOT NULL
        DEFAULT 'Activa'
        CHECK(status IN ('Activa','Inactiva'))

);

-- =========================================================
-- TABLE: products
--
-- Stores all products available in inventory.
-- =========================================================

CREATE TABLE IF NOT EXISTS products (

    code INTEGER PRIMARY KEY AUTOINCREMENT,

    name TEXT NOT NULL,

    brand TEXT,

    category_id INTEGER NOT NULL,

    status TEXT NOT NULL
        DEFAULT 'Activo'
        CHECK(status IN ('Activo','Inactivo')),

    purchase_price REAL NOT NULL
        CHECK(purchase_price >= 0),

    sale_price REAL NOT NULL
        CHECK(sale_price >= 0),

    entry_date TEXT NOT NULL,

    current_stock INTEGER NOT NULL
        CHECK(current_stock >= 0),

    minimum_stock INTEGER NOT NULL
        CHECK(minimum_stock >= 0),

    image_path TEXT,

    description TEXT,

    FOREIGN KEY(category_id)
        REFERENCES categories(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT

);

-- =========================================================
-- TABLE: users
--
-- Stores all system users.
-- =========================================================

CREATE TABLE IF NOT EXISTS users (

    id INTEGER PRIMARY KEY AUTOINCREMENT,

    username TEXT NOT NULL UNIQUE,

    password TEXT NOT NULL,

    role TEXT NOT NULL
        CHECK(role IN ('Administrador','Empleado')),

    status TEXT NOT NULL
        CHECK(status IN ('Activo','Inactivo'))

);

-- =========================================================
-- TABLE: sales
--
-- Stores the general information of every completed sale.
-- =========================================================

CREATE TABLE IF NOT EXISTS sales (

    id INTEGER PRIMARY KEY AUTOINCREMENT,

    invoice_number TEXT NOT NULL UNIQUE,

    date TEXT NOT NULL,

    customer TEXT NOT NULL,

    seller TEXT NOT NULL,

    subtotal REAL NOT NULL
        CHECK(subtotal >= 0),

    iva REAL NOT NULL
        CHECK(iva >= 0),

    discount REAL NOT NULL
        CHECK(discount >= 0),

    total REAL NOT NULL
        CHECK(total >= 0),

    payment_method TEXT NOT NULL
        CHECK(payment_method IN ('Efectivo','Transferencia')),

    amount_received REAL NOT NULL
        CHECK(amount_received >= 0),

    change_amount REAL NOT NULL
        CHECK(change_amount >= 0)

);

-- =========================================================
-- TABLE: sale_details
--
-- Stores every product belonging to a sale.
--
-- Historical information such as product name and price is
-- preserved to avoid changes if the product is modified later.
-- =========================================================

CREATE TABLE IF NOT EXISTS sale_details (

    id INTEGER PRIMARY KEY AUTOINCREMENT,

    sale_id INTEGER NOT NULL,

    product_code INTEGER NOT NULL,

    product_name TEXT NOT NULL,

    unit_price REAL NOT NULL
        CHECK(unit_price >= 0),

    quantity INTEGER NOT NULL
        CHECK(quantity > 0),

    subtotal REAL NOT NULL
        CHECK(subtotal >= 0),

    FOREIGN KEY(sale_id)
        REFERENCES sales(id)
        ON DELETE CASCADE,

    FOREIGN KEY(product_code)
        REFERENCES products(code)
        ON UPDATE CASCADE

);

-- =========================================================
-- INDEXES
--
-- Improve query performance on frequently used foreign keys.
-- =========================================================

CREATE INDEX IF NOT EXISTS idx_products_category
ON products(category_id);

CREATE INDEX IF NOT EXISTS idx_sale_details_sale
ON sale_details(sale_id);

CREATE INDEX IF NOT EXISTS idx_sale_details_product
ON sale_details(product_code);

-- =========================================================
-- END OF SCHEMA
-- =========================================================