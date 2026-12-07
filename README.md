# Sistema de Gestión Escolar

## Tecnologías utilizadas

| Componente | Tecnología |
|---|---|
| Backend | Spring Boot |
| Frontend | Angular |
| Base de datos | MySQL |
| Caché y almacenamiento en memoria | Redis |
| Seguridad y autenticación | Spring Security |
| Autenticación basada en tokens | JWT (JSON Web Token) |
| Cifrado de contraseñas | BCrypt |
| Gestión de sesiones | MySQL |
| Documentación de API | Swagger / OpenAPI |
| Contenedores | Docker |
| Orquestación de servicios | Docker Compose |

## Configuración de Redis con Docker

Redis se ejecuta mediante Docker Compose utilizando la imagen `redis:7-alpine`.

### Estructura de archivos

```text
sistema-gestion-escolar/
├── redis/
│   └── redis.conf
└── docker-compose.yml
```

### Configuración de Redis

Archivo: `redis/redis.conf`

- Puerto: `6379`.
- Autenticación mediante contraseña.
- Persistencia AOF habilitada.
- Directorio de almacenamiento: `/data`.
- Memoria máxima: `256 MB`.
- Política de expulsión: `allkeys-lru`.

### Docker Compose

Archivo: `docker-compose.yml`

- Imagen: `redis:7-alpine`.
- Contenedor: `redis`.
- Puerto local: `127.0.0.1:6379`.
- Volumen persistente: `redis_data`.
- Reinicio automático: `unless-stopped`.
- Healthcheck para verificar el funcionamiento del servicio.

### Comandos Docker

**Levantar Redis**

```bash
docker compose up -d redis
```

**Verificar el estado**

```bash
docker compose ps
```

**Consultar logs**

```bash
docker compose logs redis
```

**Comprobar conexión**

```bash
docker exec redis redis-cli -a 'TU_CONTRASEÑA' ping
```

**Detener Redis**

```bash
docker compose stop redis
```

**Reiniciar Redis**

```bash
docker compose restart redis
```

**Eliminar el contenedor**

```bash
docker compose down
```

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