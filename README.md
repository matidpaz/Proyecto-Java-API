# TechLab E-Commerce Backend 🚀

Este proyecto es una API REST robusta desarrollada con **Java** y **Spring Boot** para gestionar el flujo de un sistema de comercio electrónico. 
Cuenta con persistencia de datos en **MySQL** mediante **Spring Data JPA** (Hibernate) y un sistema automatizado de inicialización de datos de prueba para agilizar el desarrollo y testing.

## 🛠️ Tecnologías Utilizadas

* **Java 17 / 21**
* **Spring Boot 3.x**
* **Spring Data JPA** (Hibernate)
* **MySQL Database**
* **Jakarta Persistence (JPA)**
* **Thunder Client / Postman** (Para testing de endpoints)

## 📊 Arquitectura de la Base de Datos

El diseño de la base de datos relacional asegura la integridad y consistencia de la información mediante las siguientes entidades principales:

* **Pedido (`pedidos`):** Entidad central que encapsula la orden de compra. Mantiene una relación `@ManyToOne` con el estado.
* **Estado (`estados`):** Instancias parametrizadas que definen la situación actual del pedido (`1: Pendiente`, `2: Confirmado`, `3: Cancelado`).
* **Línea de Pedido (`linea_pedido`):** Detalle de cada artículo solicitado dentro de un pedido (`@OneToMany` bidireccional con cascada total `CascadeType.ALL`).
* **Producto (`producto`):** Artículos disponibles con stock y precio, vinculados a una categoría.
* **Categoría (`categoria`):** Clasificación de los productos (`Tecnología`, `Audio`, etc.).

---

## 🚀 Instalación y Configuración

### 1. Requisitos Previos
* Tener instalado **MySQL Server** y un cliente como **phpMyAdmin** o **MySQL Workbench**.
* Configurar tu entorno Java (JDK) y tu IDE de preferencia.

### 2. Configuración del `application.properties`
Asegurate de que las credenciales de tu base de datos coincidan en `src/main/resources/application.properties`:

```properties
spring.application.name=ecommerce
spring.datasource.url=jdbc:mysql://localhost:3606/ecommerce?useSSL=false&serverTimezone=UTC
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Configuración de Hibernate para pruebas eficientes
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
