package com.eduplatform.repository;

import com.eduplatform.model.Test;
import com.eduplatform.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TestRepository extends JpaRepository<Test, Long> {
    List<Test> findByCourse(Course course);
}
