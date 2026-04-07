# Paso a paso para ejecutar y recolectar evidencias

## A. Abrir terminal en la carpeta del proyecto

```bash
cd Microservicios_Contenerizados
```

## B. Construcción de imágenes

Ejecuta:

```bash
docker compose build
```

### Evidencia que debes tomar
- Captura completa de la terminal mostrando que se construyeron:
  - la imagen de `dockerapifestivos`
  - la imagen de `dockerapicalendario`

También puedes reforzar con:

```bash
docker images
```

Toma una captura donde aparezcan:
- imagen de la API Festivos
- imagen de la API Calendario
- imagen de Mongo
- imagen de Postgres

---

## C. Creación y arranque de contenedores

```bash
docker compose up -d
docker ps
```

### Evidencia que debes tomar
Captura donde se vean corriendo los 4 contenedores:

- `dockerbdfestivos`
- `dockerapifestivos`
- `dockerbdcalendario`
- `dockerapicalendario`

---

## D. Validación de la API de Festivos

### 1. Health check
```bash
curl http://localhost:3000/health
```

### 2. Verificar una fecha
```bash
curl http://localhost:3000/api/festivos/verificar/2026/1/1
```

Respuesta esperada:
- `Es Festivo`

### 3. Obtener festivos del año
```bash
curl http://localhost:3000/api/festivos/obtener/2026
```

### Evidencia que debes tomar
- captura del `health`
- captura de la verificación de fecha
- captura del listado de festivos en Postman o navegador

---

## E. Validación de la API de Calendario

### 1. Health check
```bash
curl http://localhost:8080/api/calendario/health
```

### 2. Consultar festivos desde Calendario
```bash
curl http://localhost:8080/api/calendario/festivos/2026
```

### 3. Generar calendario anual
> Este endpoint es **POST**

Con curl:
```bash
curl -X POST http://localhost:8080/api/calendario/generar/2026
```

### 4. Listar calendario generado
```bash
curl http://localhost:8080/api/calendario/2026
```

### Evidencia que debes tomar
- captura del `health` de calendario
- captura del `POST generar`
- captura del `GET /api/calendario/2026`
- captura de que calendario consume festivos

---

## F. Evidencia extra recomendable

### Ver logs
```bash
docker logs dockerapifestivos
docker logs dockerapicalendario
```

### Mostrar red creada por Docker Compose
```bash
docker network ls
```

### Mostrar detalles de un contenedor
```bash
docker inspect dockerapifestivos
docker inspect dockerapicalendario
```

---

## G. Orden sugerido para el informe o entrega

1. Enunciado del examen
2. Comando de construcción de imágenes
3. Comando de creación/arranque de contenedores
4. Evidencia de `docker images`
5. Evidencia de `docker ps`
6. Evidencia de prueba API Festivos
7. Evidencia de prueba API Calendario
8. Evidencia de integración entre microservicios

---

## H. Apagar todo al final

```bash
docker compose down
```

Si necesitas dejar limpio el ambiente:

```bash
docker compose down -v
```
## I. Buscar Contenedor

```bash
docker ps -a
```

## J. Eliminar Contenedor 

```bash
docker rm -f dockerbdcalendario
```