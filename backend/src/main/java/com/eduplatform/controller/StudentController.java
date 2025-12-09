package com.eduplatform.controller;

import com.eduplatform.model.Course;
import com.eduplatform.model.Enrollment;
import com.eduplatform.service.CourseService;
import com.eduplatform.service.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    
    public StudentController(CourseService courseService, EnrollmentService enrollmentService) {
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
    }
    
    @GetMapping("/courses")
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllPublishedCourses());
    }
    
    @PostMapping("/enroll/{courseId}")
    public ResponseEntity<Enrollment> enrollCourse(@PathVariable Long courseId, Authentication auth) {
        return ResponseEntity.ok(enrollmentService.enrollStudent(courseId, auth.getName()));
    }
    
    @GetMapping("/my-courses")
    public ResponseEntity<List<Enrollment>> getMyCourses(Authentication auth) {
        return ResponseEntity.ok(enrollmentService.getStudentEnrollments(auth.getName()));
    }
}
