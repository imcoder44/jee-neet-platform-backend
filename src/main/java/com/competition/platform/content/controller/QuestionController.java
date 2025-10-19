package com.competition.platform.content.controller;

import com.competition.platform.content.entity.Chapter;
import com.competition.platform.content.entity.Question;
import com.competition.platform.content.repository.ChapterRepository;
import com.competition.platform.content.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subjects/{subjectId}/chapters/{chapterId}/questions")
public class QuestionController {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private ChapterRepository chapterRepository;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Question> createQuestion(
            @PathVariable Long chapterId,
            @RequestBody Question question) {

        // Find the parent chapter
        Chapter chapter = chapterRepository.findById(chapterId)
                .orElseThrow(() -> new RuntimeException("Chapter not found with id: " + chapterId));

        // Link the question to the chapter
        question.setChapter(chapter);

        // If the question is an MCQ and has options, link each option back to the question
        if (question.getOptions() != null && !question.getOptions().isEmpty()) {
            question.getOptions().forEach(option -> option.setQuestion(question));
        }

        Question savedQuestion = questionRepository.save(question);
        return new ResponseEntity<>(savedQuestion, HttpStatus.CREATED);
    }
}