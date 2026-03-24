package com.josimar.java_backend_api.repository;

import com.josimar.java_backend_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}