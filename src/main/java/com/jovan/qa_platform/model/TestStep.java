package com.jovan.qa_platform.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class TestStep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;    // CLICK, TYPE, NAVIGATE
    private String selector;  // CSS selector
    private String value;     // input text or URL
    private int stepOrder;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "test_case_id")
    private TestCase testCase;

    public TestStep() {}

    public Long getId() { return id; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getSelector() { return selector; }
    public void setSelector (String selector) { this.selector = selector; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public int getStepOrder() { return stepOrder; }
    public void setStepOrder(int stepOrder) { this.stepOrder = stepOrder; }

    public TestCase getTestCase() { return testCase; }
    public void setTestCase(TestCase testCase) { this.testCase = testCase; }

}
