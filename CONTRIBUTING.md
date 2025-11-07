# Contribuir a PawFlow

¡Gracias por tu interés!

## Requisitos
- Java 17 (o el que requiera el proyecto)
- Gradle Wrapper (`./gradlew`) incluido en el repo
- Git

## Flujo
1. Crea una rama desde `main`: `git checkout -b feat/nombre-corto`.
2. Commits con [Conventional Commits](https://www.conventionalcommits.org/es/v1.0.0/).
3. Corre linters y tests: `./gradlew clean test`.
4. Abre tu Pull Request hacia `main` y linkea el issue.

## Estilo
- Mantén las clases y paquetes con nombres claros.
- Evita duplicación; extrae utilidades compartidas en `src/test/java/.../utils`.
- Configura datos sensibles vía variables de entorno, nunca en el repo.
