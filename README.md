# 🔐 Auth Service

Servicio de autenticación y autorización desarrollado con **Spring Boot**, responsable de gestionar el registro de usuarios, autenticación mediante JWT y autorización basada en roles dentro de una arquitectura de microservicios para un sistema de delivery.

---

## 🚀 Tecnologías

| Tecnología | Versión |
|------------|----------|
| Java | 17 |
| Spring Boot | 4.1.0 |
| Spring Security | 7.x |
| Spring Data JPA | 4.1.0 |
| MySQL | 8+ |
| JWT (JJWT) | 0.12.6 |
| Maven | 3.x |
| Lombok | Última |
| SpringDoc OpenAPI | 2.8.6 |

---

## 📦 Características

- Registro de usuarios
- Inicio de sesión
- Autenticación mediante JWT
- Autorización basada en roles
- Contraseñas cifradas con BCrypt
- Validación de datos
- Manejo global de excepciones
- Documentación con Swagger/OpenAPI

---

## 🔐 Seguridad

- Spring Security
- JWT Authentication
- Stateless Authentication
- BCrypt Password Encoder
- Role-Based Authorization

---

## 📡 API

| Método | Endpoint | Descripción |
|---------|----------|-------------|
| POST | `/api/auth/register` | Registrar usuario |
| POST | `/api/auth/login` | Iniciar sesión |
| GET | `/api/usuarios/me` | Obtener perfil |
| PUT | `/api/usuarios/me` | Actualizar perfil |

---

## 🛣️ Estado del Proyecto

Este repositorio corresponde únicamente al **Auth Service**, el primer microservicio de un sistema de delivery construido con Spring Boot y Spring Cloud.

### ✅ Implementado

- Auth Service

### 🚧 Próximamente

- User Service
- Restaurant Service
- Product Service
- Order Service
- Payment Service
- Delivery Service
- Notification Service
- API Gateway
- Config Server
- Eureka Server

---

## 🏗️ Arquitectura del Proyecto

El sistema completo estará compuesto por microservicios independientes, donde cada servicio será responsable de una única funcionalidad del negocio.

La comunicación entre servicios utilizará:

- **OpenFeign** para comunicación síncrona mediante APIs REST.
- **Apache Kafka** para comunicación asíncrona basada en eventos.
- **JWT** para autenticación y autorización.
- **API Gateway** como punto de entrada único.
- **Eureka Server** para el descubrimiento de servicios.
- **Config Server** para la configuración centralizada.

El frontend será desarrollado con **Angular**, consumiendo las APIs expuestas por los microservicios.

---

## 🎯 Objetivo

Construir una plataforma de delivery escalable basada en una arquitectura de microservicios, aplicando buenas prácticas de desarrollo con Spring Boot, Spring Cloud, Docker y Angular.

---

## 👨‍💻 Autor

**Andy CG**

Backend Java Developer
