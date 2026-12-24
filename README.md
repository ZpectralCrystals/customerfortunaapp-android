# Customer Fortuna para Android

Aplicación Android para clientes de Fortuna, desarrollada con Kotlin y Jetpack Compose.

## Mi participación

Mi trabajo en este proyecto se enfocó principalmente en el desarrollo frontend: construir y ajustar pantallas y navegación con Jetpack Compose, además de integrar la aplicación con el backend mediante sus APIs usando Retrofit, OkHttp y Gson.

## Tecnologías

- Kotlin y Android Gradle Plugin
- Jetpack Compose y Navigation Compose
- Hilt para inyección de dependencias
- Retrofit, OkHttp y Gson para consumo de APIs
- Coroutines para trabajo asíncrono
- DataStore Preferences para estado de sesión
- Firebase y Google Play Services
- Gradle con catálogo centralizado de versiones

## Estructura

- `app`: interfaz, navegación, pantallas y configuración de dependencias
- `domain`: modelos, contratos de repositorios y casos de uso
- `data`: implementaciones de repositorios y mapeo de datos
- `network`: servicios API, DTOs, interceptores y almacenamiento de tokens
- `core`: utilidades compartidas

## Requisitos

- Android Studio
- JDK 17 para ejecutar Gradle; la app configura el bytecode JVM en 11
- Android SDK 36

La app requiere la configuración Firebase autorizada en `app/google-services.json`. Ese archivo no debe incluirse en repositorios públicos; cada entorno debe obtenerlo desde su administrador de Firebase.

## Compilar

En Windows:

```powershell
.\gradlew.bat :app:assembleDebug
```

En macOS o Linux:

```bash
./gradlew :app:assembleDebug
```

## Pruebas

```bash
./gradlew test
./gradlew connectedCheck
```

El repositorio contiene actualmente pruebas de plantilla; se recomienda agregar pruebas unitarias para casos de uso y repositorios antes de una entrega de producción.
