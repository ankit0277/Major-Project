package com.eduplatform.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "courses")
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(length = 2000)
    private String description;
    
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private User teacher;
    
    private String category;
    private Double price;
    private String thumbnailUrl;
    private String level;
    private Integer duration;
    private Boolean isPublished = false;
    
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Video> videos;
    
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Enrollment> enrollments;
    
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
}
