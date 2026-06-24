# Scary Movie API

API REST simple desarrollada con Spring Boot para una practica de despliegue en Render.

## Endpoints

| Metodo | Ruta | Descripcion |
| --- | --- | --- |
| GET | `/api/scary-movie` | Mensaje de bienvenida |
| GET | `/api/scary-movie/movies` | Lista de peliculas |
| GET | `/api/scary-movie/movies/{id}` | Pelicula por identificador |
| GET | `/api/scary-movie/characters` | Lista de personajes |
| GET | `/api/scary-movie/quotes` | Lista de frases originales inspiradas en la saga |

## Ejecutar localmente

En Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

En macOS/Linux:

```bash
./mvnw spring-boot:run
```

Despues abre:

```text
http://localhost:8080/api/scary-movie/movies
```

## Despliegue en Render

1. Sube este proyecto a GitHub.
2. En Render, crea un nuevo `Web Service`.
3. Conecta el repositorio.
4. Elige `Docker` como runtime si Render detecta el `Dockerfile`.
5. Crea el servicio y espera el deploy.
6. Para probar la API, abre una ruta como:

```text
https://TU-SERVICIO.onrender.com/api/scary-movie/movies
```
