package com.eduplatform.service;

import com.eduplatform.model.Enrollment;
import com.eduplatform.model.Course;
import com.eduplatform.model.User;
import com.eduplatform.repository.EnrollmentRepository;
import com.eduplatform.repository.CourseRepository;
import com.eduplatform.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    
    public EnrollmentService(EnrollmentRepository enrollmentRepository, 
                           CourseRepository courseRepository, 
                           UserRepository userRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }
    
    public Enrollment enrollStudent(Long courseId, String studentEmail) {
        User student = userRepository.findByEmail(studentEmail)
            .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found"));
        
        if (enrollmentRepository.findByStudentAndCourse(student, course).isPresent()) {
            throw new RuntimeException("Already enrolled");
        }
        
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        return enrollmentRepository.save(enrollment);
    }
    
    public List<Enrollment> getStudentEnrollments(String studentEmail) {
        User student = userRepository.findByEmail(studentEmail)
            .orElseThrow(() -> new RuntimeException("Student not found"));
        return enrollmentRepository.findByStudent(student);
    }
}
