# CineJDBC

Aplicación web con Spring Boot y JDBC para la gestión de películas y directores.

## Requisitos

- Java 21
- Maven 3.9+

## Ejecución

Desde la carpeta del proyecto:

```bash
mvn spring-boot:run
```

La aplicación se inicia en `http://localhost:8080`.

## URLs principales

- `http://localhost:8080/` (redirige al listado de películas)
- `http://localhost:8080/peliculas` (listado y filtro de películas)
- `http://localhost:8080/peliculas/nueva` (alta de película)
- `http://localhost:8080/directores` (listado de directores)
- `http://localhost:8080/directores/nuevo` (alta de director)
- `http://localhost:8080/h2-console` (consola H2)

## Consola H2

- JDBC URL: `jdbc:h2:mem:cinedb`
- Usuario: `sa`
- Contraseña: *(vacía)*
