package com.competition.platform.user.repository;

import com.competition.platform.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA will automatically generate the query: "SELECT * FROM users WHERE email = ?"
    Optional<User> findByEmail(String email);
}