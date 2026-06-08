package org.example.springboot_webflux.repository;

import org.example.springboot_webflux.entity.User;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface UserRepository
        extends ReactiveCrudRepository<User, Long> {

}
