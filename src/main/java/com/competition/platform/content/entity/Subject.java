package com.competition.platform.content.entity;

import jakarta.persistence.*;
import java.util.Set; // Important: use java.util.Set

@Entity
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    // This defines the "one" side of the relationship.
    // One Subject has many Chapters.
    // mappedBy = "subject": Tells Hibernate that the 'subject' field in the Chapter entity owns this relationship.
    // cascade = CascadeType.ALL: If we delete a Subject, all its Chapters will also be deleted.
    // orphanRemoval = true: If we remove a Chapter from this set, it should be deleted from the database.
    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<Chapter> chapters;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Chapter> getChapters() {
        return chapters;
    }

    public void setChapters(Set<Chapter> chapters) {
        this.chapters = chapters;
    }
}