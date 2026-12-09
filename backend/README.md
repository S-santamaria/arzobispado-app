# Backend - Red Patrimonial de Santiago (Arzobispado)

Spring Boot + JPA + MySQL + Spring Security con JWT.

## 1. Requisitos

- JDK 17+
- Maven (o usar el que trae tu IDE)
- MySQL corriendo en local (puerto 3306)

## 2. Configuración antes de correr

Edita `src/main/resources/application.properties`:

- `spring.datasource.username` / `spring.datasource.password`: tus credenciales de MySQL.
- `app.jwt.secret`: cámbiala por una clave propia (mínimo 32 caracteres).

No necesitas crear la base de datos a mano: `createDatabaseIfNotExist=true` en la URL la crea sola,
y `spring.jpa.hibernate.ddl-auto=update` crea las tablas a partir de las entidades.

## 3. Cómo correrlo

Desde IntelliJ/Eclipse: abre la carpeta como proyecto Maven y ejecuta `BackendApplication`.

Desde la terminal:
```
mvn spring-boot:run
```

Al levantar, `DataSeeder` carga datos ficticios automáticamente:

**Usuarios de prueba** (mismos que en la app Android, clave `123456` para los tres):
- `turista@arzobispado.cl` (TURISTA)
- `colegio@arzobispado.cl` (COLEGIO)
- `encargado@arzobispado.cl` (ENCARGADO, asignado a la Catedral)

**Recintos**: Catedral Metropolitana, Iglesia San Francisco, Iglesia de Santo Domingo (con lat/lng reales).

**Eventos**: uno en la Catedral, otro en San Francisco.

**Guías**: 2 guías disponibles.

## 4. Endpoints

Base URL: `http://localhost:8080`

### Auth (públicos)
- `POST /api/auth/registro` → `{ nombreCompleto, correo, contrasena, rol: "TURISTA|COLEGIO|ENCARGADO", recintoAsignadoId? }`
- `POST /api/auth/login` → `{ correo, contrasena }` → devuelve `{ token, usuarioId, nombreCompleto, rol }`

Para los endpoints protegidos, agrega el header:
```
Authorization: Bearer <token>
```

### Recintos
- `GET /api/recintos` — público
- `GET /api/recintos/{id}` — público
- `POST /api/recintos` — **requiere rol ENCARGADO**
- `PUT /api/recintos/{id}` — **requiere rol ENCARGADO**
- `PATCH /api/recintos/{id}/estado` — **requiere rol ENCARGADO** → `{ "estado": "ABIERTO|CERRADO|EN_CELEBRACION" }`
- `DELETE /api/recintos/{id}` — **requiere rol ENCARGADO**

### Eventos
- `GET /api/eventos` o `GET /api/eventos?recintoId=1` — público
- `POST /api/eventos` — **requiere rol ENCARGADO** → `{ recintoId, titulo, descripcion, fecha: "2026-11-02", tipo }`
- `DELETE /api/eventos/{id}` — **requiere rol ENCARGADO**

### Rutas patrimoniales
- `GET /api/rutas` — requiere estar logeado
- `GET /api/rutas/{id}` — requiere estar logeado
- `POST /api/rutas` — requiere estar logeado (turista o colegio) → `{ titulo, descripcion, recintoIds: [1,2,3] }`
- `DELETE /api/rutas/{id}` — requiere estar logeado

### Visitas (agendamiento)
- `GET /api/visitas/mias` — requiere estar logeado
- `POST /api/visitas` — requiere estar logeado → `{ recintoId? , rutaId?, fecha, hora, cantidadPersonas, requiereGuia }`
- `PATCH /api/visitas/{id}/cancelar` — requiere estar logeado

## 5. Probar con Postman (uno de los requisitos del curso)

1. `POST /api/auth/login` con `{"correo":"encargado@arzobispado.cl","contrasena":"123456"}` → copia el `token` de la respuesta.
2. En la pestaña **Authorization** de las siguientes requests, elige tipo **Bearer Token** y pega el token.
3. Prueba `PATCH /api/recintos/1/estado` con `{"estado":"EN_CELEBRACION"}` — debería funcionar porque el token es de un ENCARGADO.
4. Repite el login con `turista@arzobispado.cl` y prueba el mismo `PATCH` — debería devolver 403 (prohibido), porque un turista no puede cambiar el estado de un recinto.

## 6. Qué falta para el 100% (fuera del alcance de esta entrega)

- Asignación real de guías por disponibilidad de horario (hoy solo toma "el primero disponible").
- Subida de archivos para los recursos multimedia de la ficha patrimonial (hoy es solo una URL/texto).
- Tests unitarios (pide el documento "Pruebas unitarias" como parte del alcance de ingeniería).
- Conectar esto con la app Android vía Retrofit (reemplazar `ConexionBD`/`RepositorioDatos` por llamadas HTTP a esta API).
