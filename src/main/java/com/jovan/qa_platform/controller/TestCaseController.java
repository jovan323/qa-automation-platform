package com.jovan.qa_platform.controller;

import com.jovan.qa_platform.model.TestCase;
import com.jovan.qa_platform.repository.TestCaseRepository;
import com.jovan.qa_platform.service.TestCaseService;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/testcases")
public class TestCaseController {

    private final TestCaseService service;
    private final TestCaseRepository testCaseRepository;

    public TestCaseController(TestCaseService service, TestCaseRepository testCaseRepository) {
        this.service = service;
        this.testCaseRepository = testCaseRepository;
    }

    @PostMapping
    public TestCase create(@RequestBody TestCase testCase) {
        return service.save(testCase);
    }

    @GetMapping
    public List<TestCase> getAll() {
        return service.getAll();
    }

    @PostMapping("/{id}/run")
    public String runTest(@PathVariable Long id) {
        service.runTestAsync(id);
        return "Test started";
    }

//    @GetMapping("/{id}/result")
//    public ResponseEntity<?> getResult(@PathVariable Long id) {
//        return testCaseRepository.findById(id)
//                .map(tc -> ResponseEntity.ok(tc.getLastResult()))
//                .orElse(ResponseEntity.notFound().build());
//    }

@GetMapping("/{id}/result")
public ResponseEntity<?> getResult(@PathVariable Long id) {

    System.out.println("RESULT ENDPOINT HIT");

    return testCaseRepository.findById(id)
            .map(tc -> {
                if (tc.getLastResult() == null) {
                    return ResponseEntity.ok("Result is NULL (not persisted)");
                }
                return ResponseEntity.ok(tc.getLastResult());
            })
            .orElse(ResponseEntity.notFound().build());
}
}
