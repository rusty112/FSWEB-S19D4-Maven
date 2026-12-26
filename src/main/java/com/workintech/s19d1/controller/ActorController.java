package com.workintech.s19d1.controller;

import com.workintech.s19d1.dto.ActorRequest;
import com.workintech.s19d1.dto.ActorResponse;
import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.service.ActorService;
import com.workintech.s19d1.util.HollywoodValidation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/actor")
public class ActorController {
    private final ActorService actorService;

    @Autowired
    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    @GetMapping
    public List<ActorResponse> findAll() {
        return actorService.findAll().stream().map(ActorResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ActorResponse findById(@PathVariable Long id) {
        HollywoodValidation.validateId(id);
        return ActorResponse.from(actorService.findById(id));
    }

    @PostMapping
    public ActorResponse save(@RequestBody ActorRequest request) {
        Actor actor = request.getActor();
        HollywoodValidation.validateActor(actor);
        request.getMovies().forEach(movie -> {
            HollywoodValidation.validateMovie(movie);
            actor.addMovie(movie);
        });
        return ActorResponse.from(actorService.save(actor));
    }

    @PutMapping("/{id}")
    public ActorResponse update(@PathVariable Long id, @RequestBody Actor actor) {
        HollywoodValidation.validateId(id);
        HollywoodValidation.validateActor(actor);
        Actor existing = actorService.findById(id);
        actor.setId(id);
        if (actor.getMovies() == null || actor.getMovies().isEmpty()) {
            actor.setMovies(existing.getMovies());
        }
        return ActorResponse.from(actorService.save(actor));
    }

    @DeleteMapping("/{id}")
    public ActorResponse delete(@PathVariable Long id) {
        HollywoodValidation.validateId(id);
        Actor actor = actorService.findById(id);
        actorService.delete(actor);
        log.info("Actor silindi, id: {}", id);
        return ActorResponse.from(actor);
    }
}
