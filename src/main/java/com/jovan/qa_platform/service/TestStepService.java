package com.jovan.qa_platform.service;

import com.jovan.qa_platform.model.TestCase;
import com.jovan.qa_platform.model.TestStep;
import com.jovan.qa_platform.repository.TestCaseRepository;
import com.jovan.qa_platform.repository.TestStepRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestStepService {

    private final TestStepRepository stepRepository;
    private final TestCaseRepository testCaseRepository;

    public TestStepService(TestStepRepository stepRepository,
                           TestCaseRepository testCaseRepository) {
        this.stepRepository = stepRepository;
        this.testCaseRepository = testCaseRepository;
    }

    // CREATE
    public TestStep createStep(Long testCaseId, TestStep step) {

        TestCase testCase = testCaseRepository.findById(testCaseId)
                .orElseThrow(() -> new RuntimeException("TestCase not found"));

        // VALIDATION
        if (stepRepository.existsByTestCaseIdAndStepOrder(testCaseId, step.getStepOrder())) {
            throw new RuntimeException("Step with order " + step.getStepOrder() + " already exists for this test case");
        }

        step.setTestCase(testCase);

        return stepRepository.save(step);
    }

    // READ (all steps for test case)
    public List<TestStep> getSteps(Long testCaseId) {
        return stepRepository.findByTestCaseIdOrderByStepOrder(testCaseId);
    }

    // UPDATE
    public TestStep updateStep(Long id, TestStep updatedStep) {
        TestStep existing = stepRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Step not found"));

        // Prevent duplicate stepOrder
        if (existing.getStepOrder() != (updatedStep.getStepOrder()) &&
                stepRepository.existsByTestCaseIdAndStepOrder(
                        existing.getTestCase().getId(),
                        updatedStep.getStepOrder())) {

            throw new RuntimeException("Step order already exists");

        }
        existing.setAction(updatedStep.getAction());
        existing.setSelector(updatedStep.getSelector());
        existing.setValue(updatedStep.getValue());
        existing.setStepOrder(updatedStep.getStepOrder());

        return stepRepository.save(existing);
    }
    // DELETE
    public void deleteStep (Long id) {
        if (!stepRepository.existsById(id)) {
            throw new RuntimeException("Step not found");
        }
        stepRepository.deleteById(id);
    }
}
