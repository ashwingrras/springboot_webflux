package org.example.springboot_webflux.service;

import lombok.RequiredArgsConstructor;

import org.example.springboot_webflux.entity.User;
import org.example.springboot_webflux.repository.UserRepository;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public Mono<User> save(User user){
        return repository.save(user);
    }

    public Flux<User> findAll(){
        return repository.findAll();
    }

    public Mono<User> findById(Long id){
        return repository.findById(id);
    }

    public Mono<Void> delete(Long id){
        return repository.deleteById(id);
    }

    public Mono<User> update(Long id, User request){

        return repository.findById(id)
                .flatMap(user -> {

                    user.setName(request.getName());
                    user.setEmail(request.getEmail());

                    return repository.save(user);
                });
    }
}
