package com.workintech.s19d1.util;

import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.entity.Movie;
import com.workintech.s19d1.exceptions.ApiException;
import org.springframework.http.HttpStatus;

public class HollywoodValidation {

    private HollywoodValidation() {
    }

    public static void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new ApiException("id must be greater than 0: " + id, HttpStatus.BAD_REQUEST);
        }
    }

    public static void validateActor(Actor actor) {
        if (actor == null || isBlank(actor.getFirstName()) || isBlank(actor.getLastName())) {
            throw new ApiException("actor firstName and lastName are required", HttpStatus.BAD_REQUEST);
        }
    }

    public static void validateMovie(Movie movie) {
        if (movie == null || isBlank(movie.getName()) || isBlank(movie.getDirectorName())) {
            throw new ApiException("movie name and directorName are required", HttpStatus.BAD_REQUEST);
        }
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
