package com.jovan.qa_platform.controller;

import com.jovan.qa_platform.model.TestStep;
import com.jovan.qa_platform.repository.TestStepRepository;
import com.jovan.qa_platform.service.TestStepService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/steps")
public class TestStepController {

    private final TestStepService service;
    private final TestStepRepository testStepRepository;

    public TestStepController(TestStepService service, TestStepRepository testStepRepository) {
        this.service = service;
        this.testStepRepository = testStepRepository;
    }

    // CREATE STEP
    @PostMapping("/{testCaseId}")
    public ResponseEntity<?> createStep(@PathVariable Long testCaseId,
                                     @RequestBody TestStep step) {
        try {
            TestStep createdStep = service.createStep(testCaseId, step);
            return ResponseEntity.ok(createdStep);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // READ ALL STEPS FOR TEST CASE
    @GetMapping("/{testCaseId}")
    public ResponseEntity<?> getSteps(@PathVariable Long testCaseId) {
        try {
            List<TestStep> steps = service.getSteps(testCaseId);
            return ResponseEntity.ok(steps);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // UPDATE STEP
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStep(@PathVariable Long id,
                                        @RequestBody TestStep step) {
        try {
            TestStep updated = service.updateStep(id, step);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE STEP
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStep(@PathVariable Long id) {
        try {
            service.deleteStep(id);
            return ResponseEntity.ok("Deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}