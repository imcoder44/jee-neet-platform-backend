package com.competition.platform.submission.service;

import com.competition.platform.content.entity.Option;
import com.competition.platform.content.entity.Question;
import com.competition.platform.content.repository.QuestionRepository;
import com.competition.platform.submission.dto.SubmissionRequest;
import com.competition.platform.submission.dto.SubmissionResponse;
import com.competition.platform.submission.entity.Submission;
import com.competition.platform.submission.repository.SubmissionRepository;
import com.competition.platform.user.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.competition.platform.user.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired // <-- INJECT THE USER REPOSITORY
    private UserRepository userRepository;

    @Transactional // Ensures all database operations in this method complete or none do.
    public SubmissionResponse handleSubmission(Long questionId, SubmissionRequest request, User currentUser) {

        // 1. Fetch the question the user is answering
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + questionId));

        boolean isCorrect = false;
        String feedback = "";

        // 2. Check the answer based on the question type
        switch (question.getQuestionType()) {
            case MCQ:
                // For MCQs, we assume the 'answer' in the request is the ID of the chosen option.
                long submittedOptionId = Long.parseLong(request.getAnswer());

                // Find the correct option from the question's set of options.
                Option correctOption = question.getOptions().stream()
                        .filter(Option::isCorrect)
                        .findFirst()
                        .orElseThrow(() -> new RuntimeException("MCQ question has no correct option configured."));

                if (correctOption.getId() == submittedOptionId) {
                    isCorrect = true;
                }
                break;

            case THEORY:
            case NUMERICAL:
                // For Theory and Numerical, we do a simple case-insensitive string comparison.
                if (question.getCorrectAnswer().equalsIgnoreCase(request.getAnswer().trim())) {
                    isCorrect = true;
                }
                break;
        }

        // 3. Create and save the submission record
        Submission submission = new Submission();
        submission.setUser(currentUser);
        submission.setQuestion(question);
        submission.setSubmittedAnswer(request.getAnswer());
        submission.setCorrect(isCorrect);
        submissionRepository.save(submission);

        // 4. Prepare the response
        if (isCorrect) {
            int pointsAwarded = 0;
            switch (question.getDifficulty()) {
                case EASY:
                    pointsAwarded = 10;
                    break;
                case MEDIUM:
                    pointsAwarded = 25;
                    break;
                case HARD:
                    pointsAwarded = 50;
                    break;
            }

            // Update the user's score
            currentUser.setScore(currentUser.getScore() + pointsAwarded);
            userRepository.save(currentUser); // Save the updated user to the database

            feedback = "Correct! You've been awarded " + pointsAwarded + " points.";
            // Here, you could also add logic to update the user's score.
        } else {
            feedback = "That's not quite right. Keep trying!";
        }

        return new SubmissionResponse(isCorrect, feedback);
    }
}