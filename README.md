# MediSalud - Sistema de Agendamiento de Citas Médicas

API REST desarrollada con Java y Spring Boot 3.x para gestionar médicos, pacientes y citas médicas.

## Requerimientos cubiertos

- Registro de médicos con identificador UUID autogenerado.
- Registro de pacientes con identificador UUID autogenerado.
- Registro de citas con identificador UUID autogenerado.
- Disponibilidad por franjas de 30 minutos.
- Lunes a viernes de 08:00 a 18:00.
- Sábados de 08:00 a 13:00.
- Domingos y festivos sin atención.
- Prevención de duplicidad de citas por médico.
- Prevención de conflicto paciente/médico.
- Validación de fecha de nacimiento.
- Cancelación y penalización por cancelación tardía.
- Bloqueo por tres o más penalizaciones en los últimos 30 días.
- Reprogramación validando disponibilidad.
- Listado de citas con filtros.
- Manejo consistente de errores HTTP.
- Swagger/OpenAPI.
- Pruebas unitarias y pruebas de flujo.
- Docker.
- Perfil preparado para PostgreSQL en producción.

## Arquitectura

La aplicación utiliza una arquitectura por capas:

- `controller`: exposición de endpoints REST.
- `services`: contratos e implementaciones de lógica de negocio.
- `repository`: acceso a datos mediante Spring Data JPA.
- `dto`: objetos de entrada y salida de la API.
- `entity`: entidades persistentes.
- `mapper`: mapeos mediante MapStruct.
- `config`: configuración de la aplicación y OpenAPI.
- `exception`: excepciones de negocio y manejo global mediante Controller Advice.
- `utilities`: funciones reutilizables de fechas, franjas y calendario.

La separación de responsabilidades permite mantener la lógica de negocio independiente de los controladores y facilita las pruebas unitarias.

## Tecnologías

- Java 21
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- Hibernate
- H2 para ejecución local
- PostgreSQL para producción
- MapStruct
- Spring Cache
- Bean Validation
- SpringDoc OpenAPI / Swagger
- JUnit 5
- Mockito
- Maven
- Docker

## Ejecución local

Requisitos:

- Java 21
- Maven 3.9+

Ejecutar:

```bash
mvn clean test
mvn spring-boot:run
```

También se puede construir y ejecutar:

```bash
mvn clean package
java -jar target/*.jar
```

La aplicación queda disponible normalmente en:

```text
http://localhost:8080
```

## Swagger

```text
http://localhost:8080/swagger-ui/index.html
```

OpenAPI:

```text
http://localhost:8080/v3/api-docs
```

## Docker

Construir:

```bash
docker build -t medisalud-api .
```

Ejecutar:

```bash
docker run --rm -p 8080:8080 medisalud-api
```

## Perfil de producción

El perfil `prod` está preparado para PostgreSQL mediante variables de entorno:

```text
DB_URL
DB_USERNAME
DB_PASSWORD
```

Ejemplo:

```bash
SPRING_PROFILES_ACTIVE=prod
```

No se deben almacenar credenciales reales en el repositorio.

## Pruebas

Ejecutar todas las pruebas:

```bash
mvn clean test
```

Los flujos de negocio cubiertos incluyen:

- RN-01: franjas de atención y horarios.
- RN-02: no duplicidad de citas para un médico.
- RN-03: fecha de nacimiento no futura y ausencia de fecha.
- RN-04: conflicto del paciente con el mismo médico y horario.
- RN-05: penalización por cancelación tardía y bloqueo.
- RN-06: reprogramación y validación del nuevo horario.

## Postman

La colección automatizada se encuentra en:

```text
postman/MediSalud-Pruebas-Automatizadas.postman_collection.json
```

Importar la colección en Postman y utilizar **Run collection** para ejecutar el flujo completo.

La colección utiliza UUID generados automáticamente para médico, paciente y cita.

## API principal

### Médicos

```text
POST /api/medicos
GET /api/medicos
GET /api/medicos/{id}
```

### Pacientes

```text
POST /api/pacientes
GET /api/pacientes
GET /api/pacientes/{id}
```

### Citas

```text
POST /api/citas
GET /api/citas
GET /api/citas/{id}
PATCH /api/citas/{id}/cancelar
PATCH /api/citas/{id}/reprogramar
```

## Identificadores

Médicos, pacientes y citas utilizan `UUID` autogenerado. Las referencias entre entidades también se manejan mediante UUID.

Ejemplo de médico:

```json
{
  "id": "d4248155-e446-4bcb-a805-b544354d4d21",
  "nombreCompleto": "Dra. María González",
  "especialidad": "Cardiología",
  "telefono": "555-1001",
  "email": "maria.gonzalez@medisalud.com"
}
```

Ejemplo de reserva:

```json
{
  "pacienteId": "7a5d7e6e-3d9c-4c1d-bd2c-7a4c2a9a8f10",
  "medicoId": "d4248155-e446-4bcb-a805-b544354d4d21",
  "fechaHora": "2026-08-03T08:30:00"
}
```

## Datos de prueba

Se pueden registrar médicos y pacientes desde la API. Los UUID son generados automáticamente por la aplicación.

## Despliegue en nube

El proyecto incluye Docker y configuración separada para producción, de forma que pueda desplegarse en un servicio cloud con PostgreSQL administrado.

Una vez desplegado, se recomienda configurar en el README la URL pública de la API y la URL pública de Swagger.

## Decisiones de diseño

Se aplican principios SOLID, DRY y KISS donde aportan valor. La lógica de negocio está concentrada en servicios, los repositorios abstraen el acceso a datos y MapStruct evita conversiones repetitivas entre entidades y DTO.

El manejo de excepciones se centraliza para mantener respuestas HTTP consistentes y mensajes claros.

## Despliegue en Render

El proyecto está preparado para desplegarse en Render mediante Docker y PostgreSQL.

### Archivos de despliegue

- `Dockerfile`: construcción multi-stage con Maven y Java 21.
- `render.yaml`: define el Web Service y la base de datos PostgreSQL.
- `src/main/resources/application-prod.yml`: configuración del perfil productivo.
- `.env.example`: variables de ejemplo para ejecución local.

### Despliegue

1. Subir el proyecto a GitHub.
2. Crear un Blueprint en Render usando el repositorio.
3. Render leerá `render.yaml`.
4. Se creará el Web Service `medisalud-api` y PostgreSQL `medisalud-db`.
5. El servicio utilizará el perfil `prod`.
6. Las variables de conexión a PostgreSQL se proporcionan mediante variables de entorno.

### Variables

En producción se utilizan:

- `SPRING_PROFILES_ACTIVE=prod`
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `PORT`

No se almacenan credenciales reales en el repositorio.

### URLs después del despliegue

La URL exacta la asigna Render. Una vez desplegado:

```text
https://<dominio-render>/swagger-ui/index.html
https://<dominio-render>/v3/api-docs
```

La colección Postman puede apuntar a la URL pública cambiando `baseUrl` en el environment correspondiente.

### Ejecución local

```bash
mvn clean test
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8080/swagger-ui/index.html
```

### Construcción Docker local

```bash
docker build -t medisalud-api .
docker run --rm -p 8080:8080 medisalud-api
```

## 🚀 Despliegue en la nube

### Backend - Render

- **API:** https://medisalud-api-pxef.onrender.com
- **Swagger:** https://medisalud-api-pxef.onrender.com/swagger-ui/index.html

### Base de datos

- PostgreSQL desplegado en Render.
- Las credenciales se gestionan mediante variables de entorno.


## 🚀 Demo

| Recurso | URL |
|---|---|
| 🌐 API | https://medisalud-api-pxef.onrender.com |
| 📚 Swagger | https://medisalud-api-pxef.onrender.com/swagger-ui/index.html |