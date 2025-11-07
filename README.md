# PawFlow

Automatización de pruebas (API/UI) con **Serenity BDD** + **Gradle** + **Cucumber** + **Rest-Assured**.

## Requisitos
- **Java 17** (o compatible)
- **Gradle Wrapper** (se ejecuta con `./gradlew` sin instalar Gradle globalmente)
- Acceso a la API bajo prueba (o usa los _stubs_ con WireMock)

## Levantar y ejecutar
```bash
# Opcional: limpiar artefactos previos
./gradlew clean

# Ejecutar todos los tests
./gradlew test

# Generar reporte Serenity (HTML) luego de los tests
./gradlew aggregate
```

Los reportes quedarán en `target/site/serenity/index.html` o `build/reports/serenity/index.html` según la configuración.

## Estructura (resumen)
- `build.gradle`: dependencias y plugins de Serenity/Rest-Assured/Cucumber.
- `src/test/java`: step definitions, runners y tareas Screenplay.
- `src/test/resources`: features `.feature` de Cucumber y recursos.
- `target/` o `build/`: salida de compilación y reportes (no se versiona).

## Variables de entorno
Crea un archivo `example.env` como plantilla y exporta variables en tu shell:
```bash
export API_BASE_URL="https://api.ejemplo.com"
export API_TOKEN="xxxx"
```
> **Importante**: No subas `.env` reales al repositorio.

## Buenas prácticas
- Commits siguiendo **Conventional Commits** (e.g., `feat:`, `fix:`, `test:`).
- Pull Requests pequeños con descripción y pasos para probar.
- Pruebas independientes entre sí y _idempotentes_.
- Reutiliza utilidades para _builders_, _clients_ y _matchers_.

## CI/CD (GitHub Actions)
Este repo incluye un flujo básico que compila y ejecuta los tests en cada push/PR, y publica el reporte de Serenity como artefacto.

## Licencia
MIT. Ver `LICENSE`.
