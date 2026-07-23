# 🔐 Auth Service

Microservicio de autenticación y autorización desarrollado con **Spring Boot**, responsable de gestionar el registro de usuarios, autenticación mediante JWT y autorización basada en roles dentro de una arquitectura de microservicios para un sistema de delivery.

---

## 🚀 Stack Tecnológico

| Tecnología | Versión |
|------------|----------|
| Java | 17 |
| Spring Boot | 4.1.0 |
| Spring Security | 7.x |
| Spring Data JPA | 4.1.0 |
| Spring Cloud | Próximamente |
| Spring Cloud OpenFeign | Próximamente |
| Apache Kafka | Próximamente |
| MySQL | 8+ |
| JWT (JJWT) | 0.12.6 |
| Maven | 3.x |
| Lombok | Última |
| SpringDoc OpenAPI | 2.8.6 |
| Angular | Próximamente |
| Docker | Próximamente |
| Azure App Service | Próximamente |
| Azure Container Registry | Próximamente |
| Azure DevOps | Próximamente |

---

## ✨ Características

- Registro de usuarios
- Inicio de sesión
- Autenticación mediante JWT
- Autorización basada en Roles
- Gestión de usuarios
- Gestión de roles
- Contraseñas cifradas con BCrypt
- Validación de datos
- Manejo global de excepciones
- Documentación con Swagger/OpenAPI

---

## 🔒 Seguridad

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

Este repositorio corresponde únicamente al **Auth Service**, el primer microservicio de un sistema de delivery basado en una arquitectura de microservicios.

### ✅ Implementado

- Auth Service

### 🚧 En desarrollo

- Integración con OpenFeign
- Integración con Apache Kafka
- Dockerización del servicio
- Despliegue en Microsoft Azure
- Integración continua (CI/CD)

---

## 🏗️ Arquitectura del Proyecto

El sistema completo estará compuesto por microservicios independientes desarrollados con **Spring Boot**.

La comunicación entre servicios utilizará:

- **OpenFeign** para comunicación síncrona mediante APIs REST.
- **Apache Kafka** para comunicación asíncrona basada en eventos.
- **JWT** para autenticación y autorización.
- **API Gateway** como punto de entrada del sistema.
- **Eureka Server** para el descubrimiento de servicios.
- **Config Server** para la configuración centralizada.

El frontend será desarrollado con **Angular** y consumirá las APIs a través del API Gateway.

La aplicación será contenerizada con **Docker**, desplegada en **Microsoft Azure** e integrada con **Azure DevOps** para automatizar los procesos de compilación, pruebas y despliegue.

---

## 🎯 Objetivo

Construir una plataforma de delivery escalable utilizando Spring Boot y Spring Cloud, aplicando buenas prácticas de arquitectura de microservicios, comunicación síncrona y asíncrona, despliegue en la nube y automatización mediante CI/CD.

---

## 🚧 Próximos Microservicios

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

## ☁️ Roadmap

- Implementar OpenFeign entre microservicios.
- Integrar Apache Kafka para eventos y notificaciones.
- Dockerizar todos los microservicios.
- Implementar API Gateway.
- Configurar Eureka Server.
- Configurar Config Server.
- Desplegar los microservicios en Microsoft Azure.
- Configurar CI/CD con Azure DevOps.
- Desarrollar el frontend con Angular.
- Implementar monitoreo y observabilidad.

---

## 👨‍💻 Autor

**Andy CG**

Backend Java Developer
