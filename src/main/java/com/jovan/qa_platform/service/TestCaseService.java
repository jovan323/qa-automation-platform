package com.jovan.qa_platform.service;
import com.jovan.qa_platform.model.TestCase;
import com.jovan.qa_platform.model.TestResult;
import com.jovan.qa_platform.model.TestStep;
import com.jovan.qa_platform.repository.TestCaseRepository;
import com.jovan.qa_platform.repository.TestStepRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Transactional
@Service
public class TestCaseService {
    private final TestCaseRepository repository;
    private final PlaywrightService playwrightService;
    private final TestStepRepository testStepRepository;

    public TestCaseService(TestCaseRepository repository, PlaywrightService playwrightService, TestStepRepository testStepRepository) {
        this.repository = repository;
        this.testStepRepository = testStepRepository;
        this.playwrightService = playwrightService;
    }
    // CREATE
    public TestCase save(TestCase testCase) {
        return repository.save(testCase);
    }
    // READ
    public List<TestCase> getAll() {
        return repository.findAll();
    }

// RUN TEST WITH STEPS (ASYNC)
@Transactional
public void runTestAsync(Long id) {
    // Step 1: Fetch test case
    TestCase testCase = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("TestCase not found"));

    // Step 2: set RUNNING
    testCase.setStatus("RUNNING");
    repository.save(testCase);

    // Step 3: Fetch ordered steps
    List<TestStep> steps = testStepRepository.findByTestCaseIdOrderByStepOrder(id);

    // Step 4: run async Playwright
    CompletableFuture<TestResult> future =
            playwrightService.runTestAsync(steps);

    // Step 3: update result AFTER execution
    future.thenAccept(result -> {
        // IMPORTANT: fetch fresh entity (new transaction context)
        TestCase updated = repository.findById(id)
                .orElseThrow(/*() -> new RuntimeException("TestCase not found")*/);

        updated.setStatus(result.getStatus());
//        updated.setLastResult(result);

        updated.setLastResult(
                "Status: " + result.getStatus() +
                        ", Steps: " + result.getStepsExecuted() +
                        ", Failed step: " + result.getFailedStep() +
                        ", Error: " + result.getError() +
                        ", Screenshot: " + result.getScreenshot()
        );

        repository.save(updated);
        System.out.println("RESULT: " + result.getStatus());
    });
}
}
