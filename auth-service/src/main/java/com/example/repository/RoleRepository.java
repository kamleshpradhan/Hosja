package com.example.repository;

import com.example.models.Role;
import com.example.models.UserRole;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface RoleRepository extends MongoRepository<Role,String> {
    Optional<Role> findByName(UserRole role);
}
