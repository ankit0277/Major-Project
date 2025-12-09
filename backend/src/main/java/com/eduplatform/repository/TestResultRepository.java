package com.eduplatform.repository;

import com.eduplatform.model.TestResult;
import com.eduplatform.model.User;
import com.eduplatform.model.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    List<TestResult> findByStudent(User student);
    List<TestResult> findByTest(Test test);
}
