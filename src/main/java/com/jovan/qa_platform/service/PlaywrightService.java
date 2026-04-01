package com.jovan.qa_platform.service;

import com.jovan.qa_platform.model.TestResult;
import com.jovan.qa_platform.model.TestStep;
import com.microsoft.playwright.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.management.RuntimeErrorException;
import java.nio.file.Paths;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class PlaywrightService {

    @Async
    public CompletableFuture<TestResult> runTestAsync(List<TestStep> steps) {

        Playwright playwright = null;
        Browser browser = null;
        Page page = null;

        int stepCounter = 0;

        try {
            System.out.println("START async thread");

            playwright = Playwright.create();
            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );

            page = browser.newPage();

            for (TestStep step : steps) {

                stepCounter++;
                System.out.println("Executing stage: " + step.getAction());

                Thread.sleep(2000);

                switch (step.getAction()) {
                    case "NAVIGATE":
                        page.navigate(step.getValue());
                        break;
                    case "TYPE":
                        page.fill(step.getSelector(), step.getValue());
                        break;
                    case "CLICK":
                        page.click(step.getSelector());
                        break;
                    case "ASSERT_TEXT":
                        String content = page.content();

                        if (!content.contains(step.getValue())) {
                            throw new RuntimeException("Assertion failed: text not found -> " + step.getValue());
                        }
                        break;

                    default:
                        throw new RuntimeException("Unknown action: " + step.getAction());
                }
            }

            return CompletableFuture.completedFuture(
                    new TestResult("SUCCESS", stepCounter, null, null, null)
            );

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
            String screenshotPath = null;

            // Screenshot of failure
            if (page != null) {
                try {
                    screenshotPath = "screenshots/screenshot_" + System.currentTimeMillis() + ".png";

                    page.screenshot(new Page.ScreenshotOptions()
                            .setPath(java.nio.file.Paths.get(screenshotPath)));

                } catch (Exception ignored) {

                }
            }

            return CompletableFuture.completedFuture(
                    new TestResult(
                            "FAILED",
                            stepCounter,
                            steps.get(stepCounter - 1).getAction(),
                            e.getMessage(),
                            screenshotPath)
            );

        } finally {
            if (browser != null) browser.close();
            if (playwright != null) playwright.close();
        }
    }
}