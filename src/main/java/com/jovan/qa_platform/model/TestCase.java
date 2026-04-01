package com.jovan.qa_platform.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import org.hibernate.annotations.Type;

import java.util.List;

@Entity
public class TestCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String url;
    private String status;

//    @Type(JsonType.class)
//    @Column(columnDefinition = "jsonb")
//    private TestResult lastResult;

    @Column(columnDefinition = "TEXT")
    private String lastResult;


    @JsonManagedReference
    @OneToMany(mappedBy = "testCase", cascade = CascadeType.ALL)
    private List<TestStep> steps;


    public TestCase() {}
    public TestCase(String name, String url, String status) {
        this.name = name;
        this.url = url;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }

    public String getStatus() {
        return status;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<TestStep> getSteps() {
        return steps;
    }

    public void setSteps(List<TestStep> steps) {
        this.steps = steps;
    }

//    public TestResult getLastResult() {
//        return lastResult;
//    }
//
//    public void setLastResult(TestResult lastResult) {
//        this.lastResult = lastResult;
//    }


    public String getLastResult() {
        return lastResult;
    }

    public void setLastResult(String lastResult) {
        this.lastResult = lastResult;
    }
}
