package com.workintech.s19d1.dto;

import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.entity.Gender;
import com.workintech.s19d1.entity.Movie;

import java.time.LocalDate;
import java.util.List;

public record ActorResponse(Long id, String firstName, String lastName, Gender gender, LocalDate birthDate, List<String> movies) {

    public static ActorResponse from(Actor actor) {
        List<String> movies = actor.getMovies() == null ? List.of()
                : actor.getMovies().stream().map(Movie::getName).toList();
        return new ActorResponse(actor.getId(), actor.getFirstName(), actor.getLastName(), actor.getGender(), actor.getBirthDate(), movies);
    }
}
