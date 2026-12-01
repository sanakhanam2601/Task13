package com.example.demo.MovieController;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/movies")
@RestController
public class MovieController {

    @GetMapping
    public String getAllMovies() {
        return "Displaying all movies";
    }

    @GetMapping("/{id}")
    public String getMovieById(@PathVariable int id) {
        return "Displaying movie with ID: " + id;
    }

    @GetMapping("/genre")
    public String searchMovieByGenre(@RequestParam String genre) {
        return "Searching movies in genre: " + genre;
    }

    @PostMapping
    public String addMovie(@RequestBody String movie) {
        return "Movie added successfully: " + movie;
    }

    @PutMapping("/{id}")
    public String updateMovie(@PathVariable int id,
                             @RequestBody String movie) {
        return "Movie with ID " + id +
               " updated successfully: " + movie;
    }

    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {
        return "Movie with ID " + id +
               " deleted successfully";
    }
}