# API Amadita Mock

## Descripción
Este proyecto implementa un framework de automatización para pruebas de APIs REST utilizando un servidor mock (WireMock). Está diseñado para probar el servicio de autenticación de la API de Amadita.

## Tecnologías
- Java 17
- Gradle
- JUnit 5
- Cucumber
- RestAssured
- Allure
- Log4j2
- WireMock

## Estructura del Proyecto
- `src/main/java`: Contiene la lógica principal del framework, incluyendo configuración y servicios.
- `src/test/java`: Contiene las pruebas automatizadas, configuración del servidor mock y stubs.

## Ejecución
1. Clonar el repositorio.
2. Ejecutar `gradlew test` para correr las pruebas.
3. Los reportes de Allure se generarán en la carpeta `build/reports/allure-report`.

## Configuración
La configuración global se encuentra en `ConfigManager.java`. El servidor mock utiliza un puerto dinámico para evitar conflictos.

## Contribución
Por favor, sigue las mejores prácticas descritas en el archivo `bestpractices.md` y asegúrate de que todos los tests pasen antes de realizar un pull request.

## Licencia
Este proyecto está bajo la licencia MIT.