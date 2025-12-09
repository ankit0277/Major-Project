package com.eduplatform.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tests")
@Data
public class Test {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
    
    private String title;
    private Integer duration;
    private Integer totalMarks;
    private Integer passingMarks;
    
    @OneToMany(mappedBy = "test", cascade = CascadeType.ALL)
    private List<Question> questions;
    
    private LocalDateTime createdAt = LocalDateTime.now();
}
