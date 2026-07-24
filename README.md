# 💼 SalesSystem

SalesSystem es una aplicación de escritorio para la gestión de inventario y ventas desarrollada en **Java**. El proyecto sigue la arquitectura **MVP (Model-View-Presenter)**, lo que permite mantener una separación clara entre la interfaz de usuario, la lógica de negocio y el acceso a los datos.

Actualmente, el sistema se encuentra en una etapa de evolución, centrada en la migración de la persistencia de datos de **XML** a **SQLite**, así como en la refactorización y optimización del código para mejorar su mantenibilidad, escalabilidad y rendimiento.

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
│
├── database
│   ├── connection
│   ├── dao
│   └── initializer
│
├── forms
├── model
├── presenter
├── runner
├── util
├── view
│   ├── components
│   └── theme
│
└── enums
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

- Inicio de sesión.
- Gestión de categorías.
- Gestión de productos.
- Gestión de usuarios.
- Registro de ventas.
- Historial de ventas.
- Control de inventario.
- Arquitectura desacoplada basada en MVP.
- Persistencia con SQLite.
- Las contraseñas se almacenan mediante hashes BCrypt con verificación segura.

### 🔄 Trabajo actual

- Migración completa de XML a SQLite.
- Refactorización y mejora de la arquitectura MVP.
- Mejoras en la organización del proyecto.

### 🚧 Próximas funcionalidades

- Reportes.
- Temas personalizables.
- Mejoras en la interfaz de usuario.
- Nuevas funcionalidades de administración.

---

## 📷 Capturas de pantalla

Próximamente.

---

## 👨‍💻 Autor

**Leonardo Camargo**

Java Developer

GitHub: https://github.com/leonardo-camargo-23
