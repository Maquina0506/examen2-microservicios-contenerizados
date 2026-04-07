# Examen 2 - Contenerización de Microservicios Integrados

Entrega preparada para cumplir con el **Examen 2**:

- **API de Festivos** → Node.js + Express + MongoDB
- **API de Calendario** → Spring Boot + PostgreSQL
- Red Docker: **redcalendario**
- Evidencia de construcción de imágenes y creación de contenedores

## 1. Estructura incluida

```text
Examen2_Microservicios_Contenerizados/
├─ docker-compose.yml
├─ api-festivos-express/
│  ├─ Dockerfile
│  ├─ package.json
│  ├─ mongo-init/
│  └─ src/
├─ api-calendario-springboot/
│  ├─ Dockerfile
│  ├─ pom.xml
│  ├─ dominio/
│  ├─ core/
│  ├─ aplicacion/
│  ├─ infraestructura/
│  └─ presentacion/
├─ PASO_A_PASO_EVIDENCIAS.md
└─ COMANDOS_MANUALES_PROFE.md
```

## 2. Requisitos

- Docker Desktop instalado y encendido
- Tener habilitado Docker Compose
- Puertos libres:
  - `3000` → API Festivos
  - `8080` → API Calendario
  - `27017` → MongoDB
  - `5432` → PostgreSQL

## 3. Levantar todo con Docker Compose

Ubícate en la carpeta raíz del proyecto y ejecuta:

```bash
docker compose build
docker compose up -d
docker ps
docker images
```

## 4. Servicios esperados

- API Festivos: `http://localhost:3000`
- API Calendario: `http://localhost:8080`
- MongoDB: `localhost:27017`
- PostgreSQL: `localhost:5432`

## 5. Endpoints para probar

### API Festivos
- `GET /api/festivos/verificar/{anio}/{mes}/{dia}`
- `GET /api/festivos/obtener/{anio}`
- `GET /health`

Ejemplos:
- `http://localhost:3000/api/festivos/verificar/2026/1/1`
- `http://localhost:3000/api/festivos/obtener/2026`

### API Calendario
- `GET /api/calendario/festivos/{anio}`
- `POST /api/calendario/generar/{anio}`
- `GET /api/calendario/{anio}`
- `GET /api/calendario/listar/{anio}`
- `GET /api/calendario/health`

Ejemplos:
- `http://localhost:8080/api/calendario/festivos/2026`
- `http://localhost:8080/api/calendario/generar/2026`  *(usar POST)*
- `http://localhost:8080/api/calendario/2026`

## 6. Flujo correcto para la demostración

1. Levanta los contenedores con `docker compose up -d --build`
2. Verifica contenedores con `docker ps`
3. Prueba salud de festivos:
   - `GET http://localhost:3000/health`
4. Prueba listado de festivos:
   - `GET http://localhost:3000/api/festivos/obtener/2026`
5. Prueba salud de calendario:
   - `GET http://localhost:8080/api/calendario/health`
6. Genera el calendario del año:
   - `POST http://localhost:8080/api/calendario/generar/2026`
7. Consulta el calendario persistido:
   - `GET http://localhost:8080/api/calendario/2026`

## 7. Apagar el entorno

```bash
docker compose down
```

Si también deseas borrar volúmenes:

```bash
docker compose down -v
```
