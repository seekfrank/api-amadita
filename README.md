# API Amadita Mock Prueba

## Descripción
Este proyecto implementa un framework de automatización para pruebas de APIs REST utilizando Java 17, Gradle, JUnit 5, Cucumber, RestAssured, Allure, WireMock y Pact. El objetivo es simular y probar los endpoints del servicio de autenticación de la API de Amadita utilizando un servidor mock.

## Requisitos
- Java 17
- Gradle
- Windows 11

## Instalación
1. Clona este repositorio.
2. Ejecuta `gradle build` para compilar el proyecto.
3. Ejecuta `gradle test` para correr las pruebas.

## Estructura del Proyecto
- `src/main/java`: Contiene la lógica principal del framework.
- `src/test/java`: Contiene las pruebas automatizadas.
- `src/test/resources`: Contiene archivos de configuración y datos de prueba.

## Ejecución
Para ejecutar las pruebas, utiliza el comando:
```
gradle test
```

## Reportes
Los reportes de Allure se generan automáticamente en la carpeta `build/allure-results`. Para visualizar los reportes, ejecuta:
```
allure serve build/allure-results
```

## Mock Server
El servidor mock utiliza WireMock y se configura dinámicamente en las pruebas. Todos los endpoints apuntan a `http://localhost:{puerto dinámico}`.

## Contacto
Para más información, contacta al equipo de QA.
