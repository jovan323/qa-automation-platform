package com.jovan.qa_platform.repository;
import com.jovan.qa_platform.model.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestCaseRepository extends JpaRepository<TestCase,Long> {
}