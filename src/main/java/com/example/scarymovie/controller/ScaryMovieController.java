package com.example.scarymovie.controller;

import com.example.scarymovie.model.CharacterInfo;
import com.example.scarymovie.model.Movie;
import com.example.scarymovie.model.Quote;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/scary-movie")
public class ScaryMovieController {

    private final List<Movie> movies = List.of(
            new Movie(1, "Scary Movie", 2000, "Scream y I Know What You Did Last Summer",
                    "Un grupo de estudiantes vive una parodia de peliculas slasher de los noventa."),
            new Movie(2, "Scary Movie 2", 2001, "The Haunting y The Exorcist",
                    "Los personajes visitan una mansion embrujada llena de situaciones absurdas."),
            new Movie(3, "Scary Movie 3", 2003, "The Ring y Signs",
                    "La historia mezcla cintas malditas, invasiones alienigenas y humor exagerado."),
            new Movie(4, "Scary Movie 4", 2006, "Saw, The Grudge y War of the Worlds",
                    "La saga parodia amenazas sobrenaturales y de ciencia ficcion."),
            new Movie(5, "Scary Movie 5", 2013, "Paranormal Activity y Black Swan",
                    "Una familia enfrenta eventos paranormales con un tono de comedia.")
    );

    private final List<CharacterInfo> characters = List.of(
            new CharacterInfo(1, "Cindy Campbell", "Anna Faris", "Protagonista principal de las primeras peliculas."),
            new CharacterInfo(2, "Brenda Meeks", "Regina Hall", "Mejor amiga de Cindy y fuente constante de humor directo."),
            new CharacterInfo(3, "Shorty Meeks", "Marlon Wayans", "Personaje comico relacionado con el grupo principal."),
            new CharacterInfo(4, "Ray Wilkins", "Shawn Wayans", "Amigo del grupo con escenas de humor absurdo.")
    );

    private final List<Quote> quotes = List.of(
            new Quote(1, "Cindy Campbell", "No todo lo que parece terror tiene que tomarse en serio."),
            new Quote(2, "Brenda Meeks", "En una pelicula de miedo, correr en linea recta nunca parece ser opcion."),
            new Quote(3, "Shorty Meeks", "Si algo suena raro en la casa, probablemente no deberias ir a revisar.")
    );

    @GetMapping
    public String welcome() {
        return "API de Scary Movie funcionando. Endpoints: /movies, /characters, /quotes";
    }

    @GetMapping("/movies")
    public List<Movie> getMovies() {
        return movies;
    }

    @GetMapping("/movies/{id}")
    public Movie getMovieById(@PathVariable int id) {
        return movies.stream()
                .filter(movie -> movie.id() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No existe una pelicula con id " + id));
    }

    @GetMapping("/characters")
    public List<CharacterInfo> getCharacters() {
        return characters;
    }

    @GetMapping("/quotes")
    public List<Quote> getQuotes() {
        return quotes;
    }
}
