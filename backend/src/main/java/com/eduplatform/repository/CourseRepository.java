package com.eduplatform.repository;

import com.eduplatform.model.Course;
import com.eduplatform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTeacher(User teacher);
    List<Course> findByIsPublished(Boolean isPublished);
    List<Course> findByCategory(String category);
}
