# Sistema de Gestión Escolar

## Tecnologías utilizadas

| Componente | Tecnología |
|---|---|
| Backend | Spring Boot |
| Frontend | Angular |
| Base de datos | MySQL |
| Caché y almacenamiento en memoria | Redis |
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
