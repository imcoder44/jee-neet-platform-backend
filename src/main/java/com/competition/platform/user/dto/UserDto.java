package com.competition.platform.user.dto;

// This DTO will be used to safely expose user data to the frontend,
// for example, in a leaderboard.
public class UserDto {

    private Long id;
    private String username;
    private int score;
    // We intentionally exclude email and password

    public UserDto(Long id, String username, int score) {
        this.id = id;
        this.username = username;
        this.score = score;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}