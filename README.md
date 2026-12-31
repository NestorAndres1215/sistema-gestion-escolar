# Sistema de Gestión Escolar

Plataforma web para la administración integral de una institución educativa, orientada a centralizar la gestión de usuarios, roles, permisos, sesiones y recursos académicos mediante una arquitectura modular y segura.

## Stack tecnológico

| Área                      | Tecnología           |
| ------------------------- | -------------------- |
| Backend                   | Java · Spring Boot   |
| Frontend                  | Angular · TypeScript |
| Base de datos             | MySQL                |
| Caché                     | Redis                |
| Almacenamiento de objetos | MinIO                |
| Envío de correos          | Spring Mail · SMTP   |
| Plantillas de correo      | Thymeleaf             |
| Generación de documentos  | OpenPDF              |
| Seguridad                 | Spring Security      |
| Autenticación             | JWT                  |
| Cifrado de contraseñas    | BCrypt               |
| API Documentation         | Swagger / OpenAPI    |
| Contenedores              | Docker               |
| Orquestación              | Docker Compose       |

## Arquitectura

El sistema se organiza bajo una arquitectura hexagonal, promoviendo la separación de responsabilidades, el desacoplamiento de componentes y la mantenibilidad del código.

\`\`\`text
┌─────────────────────────────┐
│          Frontend          │
│       Angular / TS         │
└──────────────┬──────────────┘
               │ HTTP / REST
┌──────────────▼────────────────┐
│          Backend              │
│         Spring Boot           │
│                               │
│  ┌──────────────────────┐     │
│  │       Domain         │     │
│  │     Application      │     │
│  │   Infrastructure     │     │
│  └──────────────────────┘     │
│                               │
│  ┌──────────┐ ┌─────────┐     │
│  │  Email   │ │   PDF   │     │
│  │  SMTP    │ │ OpenPDF │     │
│  └──────────┘ └─────────┘     │
└───────┬────────┬──────────┬───┘
        │        │          │
   ┌────▼───┐ ┌──▼────┐ ┌───▼───┐
   │ MySQL  │ │ Redis │ │ MinIO │
   └────────┘ └───────┘ └───────┘
\`\`\`

## Estructura del proyecto

\`\`\`text
sistema-gestion-escolar/
│
├── backend/
│   └── gestion-escolar-api/
│
├── frontend/
│   └── gestion-escolar-web/
│
├── infraestructura/
│   ├── docker-compose.yml
│   ├── .env
│   └── redis/
│       └── redis.conf
│
├── documentacion/
│
├── .gitignore
└── README.md
\`\`\`

## Infraestructura

Redis y MinIO se gestionan mediante Docker Compose, centralizando la configuración y administración de los servicios.

| Servicio | Tecnología            | Puerto       | Persistencia |
| -------- | --------------------- | ------------ | ------------ |
| Redis    | Redis 7 Alpine        | 6379         | `redis_data` |
| MinIO    | S3 Compatible Storage | 9000 / 9001  | `minio_data` |

### Redis

Utilizado como sistema de caché y almacenamiento en memoria para operaciones temporales y gestión de tokens.

- Autenticación mediante contraseña.
- Persistencia AOF.
- Política de memoria `allkeys-lru`.
- Volumen persistente.
- Healthcheck.

### MinIO

Almacenamiento de objetos compatible con S3, destinado a la gestión de documentos y archivos del sistema.

- API de almacenamiento: `9000`.
- Consola de administración: `9001`.
- Bucket para archivos del sistema.
- Persistencia mediante volumen Docker.
- Integración con Spring Boot mediante MinIO Java SDK.

### Configuración de variables de entorno

Archivo: `infraestructura/.env`

\`\`\`env
# Redis
REDIS_PASSWORD=tu_password_redis

# MinIO
MINIO_ACCESS_KEY=storage_admin
MINIO_SECRET_KEY=storage_password_123

# Email
MAIL_HOST=smtp.gmail.com
MAIL_PORT=587
MAIL_USERNAME=correo@example.com
MAIL_PASSWORD=tu_password_smtp
\`\`\`

Las credenciales deben ser reemplazadas por valores seguros en entornos de producción.

### Ejecución de infraestructura

Desde la raíz del proyecto:

\`\`\`bash
docker compose -f infraestructura/docker-compose.yml up -d
\`\`\`

Verificar los servicios:

\`\`\`bash
docker compose -f infraestructura/docker-compose.yml ps
\`\`\`

Consultar logs:

\`\`\`bash
docker compose -f infraestructura/docker-compose.yml logs -f
\`\`\`

Detener los servicios:

\`\`\`bash
docker compose -f infraestructura/docker-compose.yml down
\`\`\`

Los volúmenes persistentes se conservan al detener los contenedores.

## Seguridad y autenticación

La seguridad del sistema se implementa mediante Spring Security y JWT, incorporando mecanismos de autenticación, autorización y gestión de sesiones.

### Características

- Autenticación mediante Access Token y Refresh Token.
- Contraseñas cifradas mediante BCrypt.
- Cookies `HttpOnly` para el almacenamiento de tokens.
- Validación de sesiones.
- Control de acceso basado en roles y permisos.
- Gestión de sesiones mediante MySQL.
- Gestión de tokens mediante Redis.
- Protección de endpoints.
- Configuración de CORS.

### Flujo de autenticación

\`\`\`text
Angular
   │
   ▼
Solicitud de autenticación
   │
   ▼
Spring Security
   │
   ▼
Validación de credenciales
   │
   ▼
Creación de sesión en MySQL
   │
   ▼
Generación de JWT
   │
   ├── Access Token
   └── Refresh Token
   │
   ▼
Cookies HttpOnly
   │
   ▼
Acceso a recursos protegidos
\`\`\`

## Backend

El backend expone una API REST para la gestión de las funcionalidades del sistema.

### Características

- Arquitectura hexagonal.
- Separación de dominio, aplicación e infraestructura.
- API REST.
- Persistencia mediante Spring Data JPA.
- Gestión centralizada de excepciones.
- Validación de datos.
- Seguridad basada en JWT.
- Documentación mediante Swagger / OpenAPI.

## Servicio de correo electrónico

El sistema incorpora un servicio de envío de correos electrónicos mediante SMTP, integrado con Spring Boot para automatizar las comunicaciones con los usuarios de la institución educativa.

### Características

- Envío de correos electrónicos mediante SMTP.
- Integración con Spring Mail.
- Plantillas HTML mediante Thymeleaf.
- Envío de correos de bienvenida.
- Envío de códigos de verificación.
- Recuperación de contraseñas mediante correo electrónico.
- Configuración mediante variables de entorno.

## Generación de documentos PDF

El sistema incorpora un servicio de generación de documentos PDF mediante OpenPDF, permitiendo crear documentos estructurados a partir de la información almacenada en el sistema.

### Características

- Generación dinámica de documentos PDF.
- Integración con OpenPDF.
- Creación de documentos con información del sistema.
- Diseño y formato de documentos.
- Generación de reportes.
- Integración con los módulos del backend.

## Frontend

El frontend está desarrollado con Angular y consume los servicios REST del backend.

### Características

- Arquitectura modular.
- Componentes reutilizables.
- Formularios reactivos.
- Integración con API REST.
- Gestión de autenticación.
- Protección de rutas.
- Interfaz basada en Angular Material.

## Base de datos

MySQL se utiliza como sistema de persistencia principal.

La base de datos centraliza la información correspondiente a usuarios, roles, permisos, sesiones y entidades del dominio escolar.

Redis y MinIO complementan la persistencia mediante almacenamiento temporal y almacenamiento de objetos, respectivamente.

## Documentación de la API

La documentación de los endpoints se genera mediante Swagger / OpenAPI.

| Recurso      | URL                                                          |
| ------------ | ------------------------------------------------------------ |
| Swagger UI   | `http://localhost:8090/colegio/api/v1/swagger-ui/index.html` |
| API Base URL | `http://localhost:8090/colegio/api/v1`                       |

## Requisitos

- Java 21 o versión compatible con el proyecto.
- Node.js y npm.
- Angular CLI.
- MySQL.
- Docker.
- Docker Compose.

## Ejecución del proyecto

### 1. Iniciar infraestructura

\`\`\`bash
docker compose -f infraestructura/docker-compose.yml up -d
\`\`\`

### 2. Configurar variables de entorno

Configurar las variables requeridas por el backend en el archivo `.env` correspondiente.

### 3. Ejecutar backend

Desde el directorio `backend/gestion-escolar-api`:

\`\`\`bash
./mvnw spring-boot:run
\`\`\`

### 4. Ejecutar frontend

Desde el directorio `frontend/gestion-escolar-web`:

\`\`\`bash
npm install
ng serve
\`\`\`

El frontend estará disponible en:

\`\`\`text
http://localhost:4200
\`\`\`

---

**Sistema de Gestión Escolar**

Plataforma desarrollada con Java, Spring Boot y Angular.