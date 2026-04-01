package com.jovan.qa_platform.repository;

import com.jovan.qa_platform.model.TestStep;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestStepRepository extends JpaRepository<TestStep, Long> {
    List<TestStep> findByTestCaseIdOrderByStepOrder (Long testCaseId);
    boolean existsByTestCaseIdAndStepOrder(Long testCaseId, int stepOrder);
}
