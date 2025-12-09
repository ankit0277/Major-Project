package com.eduplatform.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "videos")
@Data
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
    
    private String title;
    private String videoUrl;
    private Integer duration;
    private Integer orderIndex;
    private Boolean isFree = false;
    private LocalDateTime createdAt = LocalDateTime.now();
}
