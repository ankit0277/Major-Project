package com.eduplatform.controller;

import com.eduplatform.model.Course;
import com.eduplatform.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {
    private final CourseService courseService;
    
    public TeacherController(CourseService courseService) {
        this.courseService = courseService;
    }
    
    @PostMapping("/courses")
    public ResponseEntity<Course> createCourse(@RequestBody Course course, Authentication auth) {
        return ResponseEntity.ok(courseService.createCourse(course, auth.getName()));
    }
    
    @GetMapping("/courses")
    public ResponseEntity<List<Course>> getMyCourses(Authentication auth) {
        return ResponseEntity.ok(courseService.getCoursesByTeacher(auth.getName()));
    }
    
    @PutMapping("/courses/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        return ResponseEntity.ok(courseService.updateCourse(id, course));
    }
    
    @DeleteMapping("/courses/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok().build();
    }
}
