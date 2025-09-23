package com.nsalexamy.servicefoundary.example.postgresql.repository;

import com.nsalexamy.servicefoundary.example.postgresql.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
