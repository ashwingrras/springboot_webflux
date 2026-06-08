package org.example.springboot_webflux.controller;

import lombok.RequiredArgsConstructor;

import org.example.springboot_webflux.entity.User;
import org.example.springboot_webflux.service.UserService;
import org.springframework.web.bind.annotation.*;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public Mono<User> save(
            @RequestBody User user){

        return service.save(user);
    }

    @GetMapping
    public Flux<User> getAll(){

        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<User> getById(
            @PathVariable Long id){

        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Mono<User> update(
            @PathVariable Long id,
            @RequestBody User user){

        return service.update(id, user);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(
            @PathVariable Long id){

        return service.delete(id);
    }
}
