package com.workintech.s19d1.dto;

import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.entity.Movie;

import java.time.LocalDate;
import java.util.List;

public record MovieResponse(Long id, String name, String directorName, int rating, LocalDate releaseDate, List<String> actors) {

    public static MovieResponse from(Movie movie) {
        List<String> actors = movie.getActors() == null ? List.of()
                : movie.getActors().stream().map(actor -> actor.getFirstName() + " " + actor.getLastName()).toList();
        return new MovieResponse(movie.getId(), movie.getName(), movie.getDirectorName(), movie.getRating(), movie.getReleaseDate(), actors);
    }
}
