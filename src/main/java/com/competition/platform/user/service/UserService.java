package com.competition.platform.user.service;

import com.competition.platform.security.JwtService;
import com.competition.platform.user.dto.LoginResponse;
import com.competition.platform.user.entity.User;
import com.competition.platform.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.competition.platform.user.dto.UserDto;
import org.springframework.data.domain.Sort; // <-- IMPORT THIS

import java.util.List; // <-- IMPORT THIS
import java.util.stream.Collectors; // <-- IMPORT THIS

@Service
public class UserService { // No longer implements UserDetailsService

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    // loadUserByUsername method is now GONE from here.

    public User register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public LoginResponse generateLoginToken(String email) {
        var user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        String token = jwtService.generateToken(user.getEmail());
        return new LoginResponse(token);
    }

    // --- ADD THE NEW LEADERBOARD METHOD ---
    public List<UserDto> getLeaderboard() {
        // 1. Fetch all users from the database, sorted by score in descending order.
        List<User> sortedUsers = userRepository.findAll(Sort.by(Sort.Direction.DESC, "score"));

        // 2. Convert the list of User entities into a list of UserDto objects.
        return sortedUsers.stream()
                .map(user -> new UserDto(user.getId(), user.getOriginalUsername(), user.getScore()))
                .collect(Collectors.toList());
    }
}