package com.competition.platform.content.controller;

import com.competition.platform.content.entity.Chapter;
import com.competition.platform.content.entity.Subject;
import com.competition.platform.content.repository.ChapterRepository;
import com.competition.platform.content.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects/{subjectId}/chapters")
public class ChapterController {

    @Autowired
    private ChapterRepository chapterRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Chapter> createChapter(@PathVariable Long subjectId, @RequestBody Chapter chapter) {
        // Find the parent subject first
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found with id: " + subjectId));

        // Link the chapter to the subject
        chapter.setSubject(subject);

        Chapter savedChapter = chapterRepository.save(chapter);
        return new ResponseEntity<>(savedChapter, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Chapter>> getAllChaptersForSubject(@PathVariable Long subjectId) {
        // This demonstrates a custom query method we would need to add to the repository
        // For now, let's get all chapters and filter them. In a real app, we'd add a findBySubjectId method.
        List<Chapter> allChapters = chapterRepository.findAll();
        List<Chapter> subjectChapters = allChapters.stream()
                .filter(chapter -> chapter.getSubject().getId().equals(subjectId))
                .toList();

        return ResponseEntity.ok(subjectChapters);
    }
}