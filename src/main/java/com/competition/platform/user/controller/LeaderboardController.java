package com.competition.platform.user.controller;

import com.competition.platform.user.dto.UserDto;
import com.competition.platform.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/leaderboard")
public class LeaderboardController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<UserDto>> getLeaderboard() {
        List<UserDto> leaderboard = userService.getLeaderboard();
        return ResponseEntity.ok(leaderboard);
    }
}