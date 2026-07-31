# 💼 SalesSystem

SalesSystem es una aplicación de escritorio para la gestión de inventario y ventas desarrollada en **Java**. El proyecto sigue la arquitectura **MVP (Model-View-Presenter)**, lo que permite mantener una separación clara entre la interfaz de usuario, la lógica de negocio y el acceso a los datos.

Actualmente, el sistema cuenta con una arquitectura desacoplada, persistencia de datos implementada mediante **SQLite** y almacenamiento seguro de contraseñas utilizando **BCrypt**. El proyecto continúa en desarrollo con el objetivo de incorporar nuevas funcionalidades, como reportes, personalización de temas, mejoras en la interfaz de usuario y herramientas que fortalezcan la administración del negocio.

---

## ✨ Características

- Inicio de sesión con autenticación de usuarios.
- Gestión de productos.
- Gestión de categorías.
- Gestión de usuarios.
- Registro de ventas.
- Historial de ventas.
- Control de inventario.
- Persistencia mediante SQLite.
- Protección de contraseñas utilizando el algoritmo BCrypt.
- Arquitectura desacoplada.
- Diseño modular y mantenible.

---

## 🛠 Tecnologías utilizadas

- Java
- Java Swing
- SQLite
- Maven
- FlatLaf
- Ikonli
- Git
- GitHub

---

## 🏛 Arquitectura

El proyecto sigue el patrón **MVP (Model-View-Presenter)**, lo que permite mantener una separación clara de responsabilidades entre cada capa de la aplicación.

```text
src
└── com.uptc.camargo.siaucho
    ├── database
    │   ├── dao
    │   ├── DatabaseConnection.java
    │   ├── DatabaseInitializer.java
    │   └── ScriptRunner.java
    ├── enums
    ├── forms
    ├── interfaces
    ├── model
    ├── presenter
    ├── runner
    ├── security
    ├── service.readerAndWriter
    ├── session
    ├── utils
    └── view

resources
├── config
├── database
│   └── schema.sql
├── defectUser
├── fonts
└── sistemImages
```

Esta estructura facilita el mantenimiento del código, mejora la escalabilidad del proyecto y permite realizar modificaciones sin afectar otras capas de la aplicación.

---

## 🚀 Cómo ejecutar el proyecto

### Requisitos

- Java JDK 21
- Maven
- Eclipse (recomendado) o cualquier IDE compatible con Maven

### Instalación

1. Clonar el repositorio.

```bash
git clone https://github.com/leonardo-camargo-23/SalesSystem.git
```

2. Abrir el proyecto en Eclipse.

3. Actualizar las dependencias de Maven.

4. Ejecutar la clase `Main`.

---

## 📌 Estado del proyecto

El proyecto se encuentra en desarrollo activo.

### ✅ Funcionalidades implementadas

- Inicio de sesión con autenticación segura.
- Gestión de categorías.
- Gestión de productos.
- Gestión de usuarios.
- Registro de ventas.
- Historial de ventas.
- Control de inventario.
- Persistencia de datos con SQLite.
- Contraseñas protegidas mediante hashes BCrypt.
- Inicialización automática de la base de datos mediante scripts SQL (`schema.sql`).
- Arquitectura desacoplada basada en MVP.

### ⚙️ Mejoras recientes

- Migración completa de XML a SQLite.
- Refactorización de la capa de persistencia.
- Centralización del esquema de la base de datos en `schema.sql`.
- Inicialización automática de la base de datos con `ScriptRunner`.
- Mejora del esquema con restricciones, claves foráneas e índices.
- Reorganización y limpieza del código.
- Mejora de la documentación del proyecto.

### 🚧 Próximas funcionalidades

- Reportes y estadísticas.
- Dashboard con indicadores de ventas.
- Temas personalizables (claro/oscuro).
- Búsquedas y filtros avanzados.
- Exportación de reportes (PDF y Excel).
- Integración con una API REST mediante Spring Boot.
- Sistema de respaldos y restauración de la base de datos.

---

## 📸 Capturas de pantalla

A continuación se presentan algunas de las principales interfaces del sistema, mostrando las funcionalidades implementadas para la gestión de inventario, ventas y administración.

### Inicio de sesión

<p align="center">
  <img src="screenshots/login.png" alt="Inicio de sesión" width="45%">
</p>

### Dashboard

<p align="center">
  <img src="screenshots/dashboard.png" alt="Dashboard" width="90%">
</p>

### Gestión de productos

<p align="center">
  <img src="screenshots/products.png" alt="Gestión de productos" width="48%">
  <img src="screenshots/product-form.png" alt="Formulario de producto" width="48%">
</p>

### Gestión de categorías

<p align="center">
  <img src="screenshots/categories.png" alt="Gestión de categorías" width="48%">
  <img src="screenshots/category-form.png" alt="Formulario de categoría" width="48%">
</p>

### Gestión de usuarios y preferencias

<p align="center">
  <img src="screenshots/users.png" alt="Gestión de usuarios" width="48%">
  <img src="screenshots/preferences.png" alt="Preferencias" width="48%">
</p>

### Ventas e historial

<p align="center">
  <img src="screenshots/new-sale.png" alt="Nueva venta" width="48%">
  <img src="screenshots/sales-history.png" alt="Historial de ventas" width="48%">
</p>

### Detalle de venta

<p align="center">
  <img src="screenshots/sale-details.png" alt="Detalle de venta" width="70%">
</p>

---

## 👨‍💻 Autor

**Leonardo Camargo**

Java Developer

GitHub: https://github.com/leonardo-camargo-23
