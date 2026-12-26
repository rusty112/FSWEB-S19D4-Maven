package com.workintech.s19d1.controller;

import com.workintech.s19d1.dto.MovieRequest;
import com.workintech.s19d1.dto.MovieResponse;
import com.workintech.s19d1.entity.Movie;
import com.workintech.s19d1.service.MovieService;
import com.workintech.s19d1.util.HollywoodValidation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/movie")
public class MovieController {
    private final MovieService movieService;

    @Autowired
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<MovieResponse> findAll() {
        return movieService.findAll().stream().map(MovieResponse::from).toList();
    }

    @GetMapping("/{id}")
    public MovieResponse findById(@PathVariable Long id) {
        HollywoodValidation.validateId(id);
        return MovieResponse.from(movieService.findById(id));
    }

    @PostMapping
    public MovieResponse save(@RequestBody MovieRequest request) {
        Movie movie = request.getMovie();
        HollywoodValidation.validateMovie(movie);
        request.getActors().forEach(actor -> {
            HollywoodValidation.validateActor(actor);
            movie.addActor(actor);
        });
        return MovieResponse.from(movieService.save(movie));
    }

    @PutMapping("/{id}")
    public MovieResponse update(@PathVariable Long id, @RequestBody Movie movie) {
        HollywoodValidation.validateId(id);
        HollywoodValidation.validateMovie(movie);
        Movie existing = movieService.findById(id);
        movie.setId(id);
        if (movie.getActors() == null || movie.getActors().isEmpty()) {
            movie.setActors(existing.getActors());
        }
        return MovieResponse.from(movieService.save(movie));
    }

    @DeleteMapping("/{id}")
    public MovieResponse delete(@PathVariable Long id) {
        HollywoodValidation.validateId(id);
        Movie movie = movieService.findById(id);
        movieService.delete(movie);
        log.info("Movie silindi, id: {}", id);
        return MovieResponse.from(movie);
    }
}
