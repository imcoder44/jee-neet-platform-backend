package com.competition.platform.user.entity;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails; // <-- IMPORT

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections; // <-- IMPORT

import com.competition.platform.user.enums.Role; // <-- IMPORT
import org.springframework.security.core.authority.SimpleGrantedAuthority; // <-- IMPORT
import java.util.List; // <-- IMPORT

@Entity
@Table(name = "users")
public class User implements UserDetails { // <-- IMPLEMENT THE INTERFACE

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Enumerated(EnumType.STRING) // Store "USER" or "ADMIN" in the database
    @Column(nullable = false)
    private Role role = Role.USER; // Default all new users to the USER role

    @Column(nullable = false)
    private String password;

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    @Column(nullable = false)
    private int score = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    // --- UserDetails Interface Methods ---

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Spring Security expects roles in the format "ROLE_SOMETHING"
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        // We are using email as the username for authentication
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // Account is never expired
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // Account is never locked
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Credentials are never expired
    }

    @Override
    public boolean isEnabled() {
        return true; // Account is always enabled
    }


    // --- Your Existing Getters and Setters ---
    // Note: getUsername() and getPassword() from UserDetails now override any you had before.
    // We keep the original getUsername() for your own logic if you need it,
    // but we will rename it to avoid conflict.

    public String getOriginalUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}