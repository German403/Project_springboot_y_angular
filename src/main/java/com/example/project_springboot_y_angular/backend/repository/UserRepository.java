package com.example.project_springboot_y_angular.backend.repository;

import com.example.project_springboot_y_angular.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository
        extends JpaRepository<User, Integer> {

    Optional<User> findByUsername(String username);

}