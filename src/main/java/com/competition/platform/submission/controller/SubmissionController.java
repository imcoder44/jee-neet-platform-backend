package com.competition.platform.submission.controller;

import com.competition.platform.submission.dto.SubmissionRequest;
import com.competition.platform.submission.dto.SubmissionResponse;
import com.competition.platform.submission.service.SubmissionService;
import com.competition.platform.user.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;

    @PostMapping("/questions/{questionId}/submit")
    public ResponseEntity<SubmissionResponse> submitAnswer(
            @PathVariable Long questionId,
            @RequestBody SubmissionRequest request,
            Authentication authentication) { // <-- Spring Security provides this

        // --- GETTING THE CURRENTLY LOGGED-IN USER ---
        User currentUser = (User) authentication.getPrincipal();

        SubmissionResponse response = submissionService.handleSubmission(questionId, request, currentUser);
        return ResponseEntity.ok(response);
    }
}