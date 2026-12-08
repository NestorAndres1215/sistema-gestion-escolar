# Sistema de Gestión Escolar

## Tecnologías utilizadas

| Componente | Tecnología |
|---|---|
| Backend | Spring Boot |
| Frontend | Angular |
| Base de datos | MySQL |
| Caché y almacenamiento en memoria | Redis |
| Almacenamiento de archivos | MinIO (S3 Compatible) |
| Seguridad y autenticación | Spring Security |
| Autenticación basada en tokens | JWT (JSON Web Token) |
| Cifrado de contraseñas | BCrypt |
| Gestión de sesiones | MySQL |
| Documentación de API | Swagger / OpenAPI |
| Contenedores | Docker |
| Orquestación de servicios | Docker Compose |

## Configuración de infraestructura con Docker

Redis y MinIO se ejecutan mediante Docker Compose, utilizando un único archivo de configuración para administrar ambos servicios de infraestructura.

### Estructura de archivos

```text
sistema-gestion-escolar/
├── infraestructura/
│   ├── docker-compose.yml
│   ├── .env
│   └── redis/
│       └── redis.conf
├── backend/
├── frontend/
└── documentacion/
```

### Configuración de Redis

Redis se utiliza como sistema de caché y almacenamiento en memoria para gestionar información temporal, tokens y procesos relacionados con la autenticación.

#### Características

- Imagen: `redis:7-alpine`.
- Contenedor: `redis`.
- Puerto: `6379`.
- Puerto local: `127.0.0.1:6379`.
- Autenticación mediante contraseña.
- Persistencia AOF habilitada.
- Directorio de almacenamiento: `/data`.
- Memoria máxima: `256 MB`.
- Política de expulsión: `allkeys-lru`.
- Volumen persistente: `redis_data`.
- Reinicio automático: `unless-stopped`.
- Healthcheck para verificar el funcionamiento del servicio.

#### Configuración de Redis

Archivo: `infraestructura/redis/redis.conf`

La configuración contempla autenticación mediante contraseña, persistencia AOF, límite de memoria y política de expulsión de claves.

#### Variables de entorno

Archivo: `infraestructura/.env`

```env
REDIS_PASSWORD=tu_password_redis
```

### Configuración de MinIO

MinIO se utiliza como sistema de almacenamiento de objetos compatible con S3, permitiendo almacenar documentos, imágenes y archivos asociados a las entidades del Sistema de Gestión Escolar.

#### Características

- Imagen: `docker.io/pgsty/silo:RELEASE.2026-11-12T00-00-00Z`.
- Contenedor: `minio`.
- API de almacenamiento S3: puerto `9000`.
- Consola web: puerto `9001`.
- Volumen persistente: `minio_data`.
- Reinicio automático: `unless-stopped`.
- Autenticación mediante credenciales de acceso.
- Bucket destinado al almacenamiento de archivos del sistema.

#### Variables de entorno

Archivo: `infraestructura/.env`

```env
MINIO_ACCESS_KEY=storage_admin
MINIO_SECRET_KEY=storage_password_123
```

Las credenciales se gestionan mediante variables de entorno para evitar su exposición directa en los archivos de configuración.

#### Acceso al servicio

| Componente | Dirección |
|---|---|
| API S3 | `http://localhost:9000` |
| Consola web | `http://localhost:9001` |

### Docker Compose

Archivo: `infraestructura/docker-compose.yml`

Docker Compose permite administrar Redis y MinIO desde un único archivo de configuración.

Los servicios cuentan con volúmenes persistentes independientes para conservar sus respectivos datos.

| Servicio | Imagen | Contenedor | Volumen |
|---|---|---|---|
| Redis | `redis:7-alpine` | `redis` | `redis_data` |
| MinIO | `pgsty/silo` | `minio` | `minio_data` |

### Comandos Docker

**Levantar Redis y MinIO**

```bash
docker compose -f infraestructura/docker-compose.yml up -d
```

**Verificar el estado de los servicios**

```bash
docker compose -f infraestructura/docker-compose.yml ps
```

**Consultar logs de Redis**

```bash
docker compose -f infraestructura/docker-compose.yml logs redis
```

**Consultar logs de MinIO**

```bash
docker compose -f infraestructura/docker-compose.yml logs minio
```

**Comprobar conexión de Redis**

```bash
docker exec redis redis-cli -a 'TU_CONTRASEÑA' ping
```

Respuesta esperada:

```text
PONG
```

**Detener Redis**

```bash
docker compose -f infraestructura/docker-compose.yml stop redis
```

**Detener MinIO**

```bash
docker compose -f infraestructura/docker-compose.yml stop minio
```

**Reiniciar Redis**

```bash
docker compose -f infraestructura/docker-compose.yml restart redis
```

**Reiniciar MinIO**

```bash
docker compose -f infraestructura/docker-compose.yml restart minio
```

**Detener los servicios**

```bash
docker compose -f infraestructura/docker-compose.yml down
```

Este comando elimina los contenedores y la red de Compose, pero conserva los volúmenes persistentes.

## Configuración de almacenamiento de archivos con MinIO

### Integración con Spring Boot

La integración con el backend se realiza mediante el SDK de MinIO para Java.

Dependencia Maven:

```xml
<dependency>
    <groupId>io.minio</groupId>
    <artifactId>minio</artifactId>
    <version>8.6.0</version>
</dependency>
```

#### Configuración del cliente

La clase `MinioConfig` permite configurar el cliente de almacenamiento utilizando las siguientes propiedades:

| Propiedad | Descripción |
|---|---|
| `minio.endpoint` | Endpoint del servicio MinIO. |
| `minio.access-key` | Credencial de acceso. |
| `minio.secret-key` | Credencial secreta. |
| `minio.bucket-name` | Nombre del bucket de almacenamiento. |

#### Funcionalidades de almacenamiento

| Operación | Descripción |
|---|---|
| Subida de archivos | Almacena documentos e imágenes en MinIO. |
| Descarga de archivos | Recupera objetos almacenados. |
| Eliminación de archivos | Elimina objetos del almacenamiento. |
| Gestión de buckets | Organiza los archivos mediante buckets. |
| Persistencia | Conserva los archivos mediante volúmenes Docker. |
| Verificación de conexión | Comprueba la disponibilidad del servicio al iniciar Spring Boot. |

#### Seguridad del almacenamiento

- Credenciales administradas mediante variables de entorno.
- Acceso al almacenamiento mediante el SDK de MinIO.
- Separación entre el almacenamiento de archivos y la base de datos MySQL.
- Persistencia de archivos mediante volúmenes Docker.
- Acceso controlado desde el backend.
- Evitar la exposición pública de archivos sin autorización.

## Configuración de autenticación y seguridad

La autenticación se implementa mediante Spring Security y JWT, utilizando un mecanismo de Access Token y Refresh Token para gestionar el acceso de los usuarios.

### Tecnologías utilizadas

- **Spring Security:** gestión de autenticación y autorización.
- **JWT:** generación y validación de tokens de acceso.
- **Access Token:** permite acceder a los endpoints protegidos.
- **Refresh Token:** permite renovar el Access Token cuando expira.
- **Cookies HttpOnly:** almacenamiento de los tokens para evitar su acceso directo desde JavaScript.
- **BCrypt:** cifrado de contraseñas antes de almacenarlas.
- **Redis:** almacenamiento y validación de tokens, así como control de su renovación y revocación.
- **MySQL:** almacenamiento de usuarios, roles, permisos y sesiones.

### Gestión de tokens

| Token | Función |
|---|---|
| Access Token | Autoriza las solicitudes a los endpoints protegidos. |
| Refresh Token | Permite generar un nuevo Access Token sin solicitar nuevamente las credenciales. |

### Flujo de autenticación

1. El usuario ingresa sus credenciales desde Angular.
2. Spring Security valida las credenciales.
3. Se crea una sesión de usuario en MySQL.
4. Se generan el Access Token y el Refresh Token.
5. Los tokens se envían mediante cookies `HttpOnly`.
6. Redis permite controlar la validez de los tokens.
7. El backend valida el Access Token en las solicitudes protegidas.
8. Cuando expira el Access Token, Angular solicita su renovación utilizando el Refresh Token.
9. Al cerrar sesión, se revocan los tokens y se invalida la sesión correspondiente.

### Seguridad adicional

- Contraseñas almacenadas mediante BCrypt.
- Validación del estado del usuario.
- Control de sesiones activas y revocadas.
- Validación de roles y permisos.
- Renovación de tokens mediante Refresh Token.
- Cookies configuradas con `HttpOnly` y `Secure` en producción mediante HTTPS.
- Configuración de CORS para permitir solicitudes desde el frontend autorizado.

## Configuración de variables de entorno

Las credenciales y configuraciones sensibles se gestionan mediante variables de entorno para evitar su exposición directa en el repositorio.

Archivo: `infraestructura/.env`

```env
# Redis
REDIS_PASSWORD=tu_password_redis

# MinIO
MINIO_ACCESS_KEY=storage_admin
MINIO_SECRET_KEY=storage_password_123
```

El archivo `.env` debe mantenerse fuera del control de versiones mediante `.gitignore`.

```gitignore
.env
```

En producción se deben utilizar credenciales seguras y evitar el uso de valores predeterminados.
