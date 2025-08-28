package com.example.repository;

import com.example.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository <User,String>{
    Optional<User> findByUserName(String username);
    Boolean existsByUsername(String username);
    Boolean exsistByEmail(String email);
}
