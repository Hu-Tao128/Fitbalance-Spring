# FitBalance Backend (Spring Boot + MongoDB)

Backend API para gestion nutricional de pacientes, planes semanales y registros diarios de comidas.

## Descripcion general

Este proyecto implementa una API REST con Spring Boot orientada a una app de nutricion. Permite:

- autenticacion basica de pacientes (login y cambio de contrasena),
- consulta y actualizacion de perfil de paciente,
- busqueda y almacenamiento de alimentos,
- consulta de plan semanal y plan diario,
- consulta y gestion de bitacoras diarias de comidas.

La persistencia se realiza con MongoDB usando Spring Data MongoDB.

## Stack tecnico

- Java 11
- Spring Boot 2.7.18
- Spring Web
- Spring Data MongoDB
- Spring Security (uso basico, sin JWT en el estado actual)
- Spring Validation
- RestTemplate para consumo de APIs externas
- Maven Wrapper (`mvnw` / `mvnw.cmd`)

## Estructura del proyecto

```text
src/main/java/com/fitbalance/develop
  Config/          Configuraciones de seguridad, beans y dotenv
  Controllers/     Endpoints REST
  Models/          Entidades/documentos MongoDB
  Repositories/    Interfaces Spring Data
  Utils/           Utilidades de fecha/hora (zona America/Tijuana)
```

## Requisitos

- Java 11
- Maven (opcional, ya incluye wrapper)
- Instancia de MongoDB accesible por URI

## Configuracion de entorno

El proyecto usa variables de entorno (y puede leerlas desde `.env` por `DotenvConfig`).

Variables esperadas:

- `MONGODB_URI`
- `PORT` (opcional, por defecto `3000`)
- `NUTRITIONIX_APP_ID`
- `NUTRITIONIX_APP_KEY`
- `FATSECRET_CONSUMER_KEY`
- `FATSECRET_CONSUMER_SECRET`
- `EMAIL_SERVICE`
- `EMAIL_USER`
- `EMAIL_PASS`

## Ejecucion local

1. Configura variables de entorno (o archivo `.env`).
2. Ejecuta la aplicacion:

```bash
./mvnw spring-boot:run
```

En Windows:

```bash
mvnw.cmd spring-boot:run
```

API base local: `http://localhost:3000`

## Endpoints principales

### Auth (`/auth`)

- `POST /auth/login`
- `GET /auth/user/{username}`
- `PUT /auth/patient/{id}`
- `PUT /auth/patients/change-password`

### Food (`/api`)

- `GET /api/food`
- `POST /api/search-food` (consulta Nutritionix)
- `POST /api/dailymeallogs/add-food`

### Weekly Plan (`/weeklyplan`)

- `GET /weeklyplan/latest/{patient_id}`
- `GET /weeklyplan/daily/{patient_id}`
- `POST /weeklyplan/add-weekly-meal`

### Daily Meal Logs (`/daily-meal-logs`)

- `GET /daily-meal-logs/daily-nutrition?patient_id=&date=`
- `GET /daily-meal-logs/today/{patient_id}`
- `GET /daily-meal-logs/all/{patient_id}`
- `GET /daily-meal-logs/by-date?patient_id=&date=`
- `DELETE /daily-meal-logs/{logId}/meals/{mealId}`

## Modelos (colecciones MongoDB)

- `Patients` (`User`)
- `Nutritionist` (`Nutritionist`)
- `Food` (`Food`)
- `WeeklyPlan` (`WeeklyPlan`)
- `DailyMealLogs` (`DailyMealLog`)
- `PatientMeals` (`PatientMeal`)
- `Appointments` (`Appointment`)
- `PasswordResetTokens` (`PasswordResetToken`)

## Notas del estado actual

- La configuracion de seguridad de produccion permite acceso publico a rutas principales (`/api/**`, `/auth/**`, `/weeklyplan/**`, `/daily-meal-logs/**`).
- Existen endpoints con logica parcialmente implementada (por ejemplo, alta de comida al log diario y agregado de comida semanal al log).
- El recalculo nutricional en borrado de comidas usa valores placeholder actualmente.
- La suite de pruebas es minima (`contextLoads`).

## Pruebas

Ejecutar pruebas:

```bash
./mvnw test
```

## Siguientes mejoras sugeridas

- Incorporar autenticacion/autorizacion robusta (JWT + roles).
- Completar logica pendiente de escritura de meals en logs diarios.
- Implementar calculo real de macros/calorias por porcion.
- Agregar pruebas unitarias e integracion por controller/repository.
- Documentar contrato API con OpenAPI/Swagger.
