package com.eduplatform.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "test_results")
@Data
public class TestResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;
    
    @ManyToOne
    @JoinColumn(name = "test_id")
    private Test test;
    
    private Integer score;
    private Integer totalMarks;
    private Double percentage;
    private Boolean passed;
    private LocalDateTime submittedAt = LocalDateTime.now();
}
