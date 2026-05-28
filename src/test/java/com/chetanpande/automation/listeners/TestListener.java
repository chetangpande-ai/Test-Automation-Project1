package com.chetanpande.automation.listeners;

import com.chetanpande.automation.reporting.ExtentManager;
import com.chetanpande.automation.reporting.ExtentTestManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener for logging and Extent reporting.
 */
public class TestListener implements ITestListener {

    private static final Logger LOGGER = LogManager.getLogger(TestListener.class);

    /**
     * Creates a report node when a test starts.
     *
     * @param result TestNG result
     */
    @Override
    public void onTestStart(ITestResult result) {
        String description = result.getMethod().getDescription();
        ExtentTestManager.createTest(result.getMethod().getMethodName(), description);
        LOGGER.info("Test started: {}", result.getMethod().getMethodName());
    }

    /**
     * Marks a test as passed.
     *
     * @param result TestNG result
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().pass("Test passed.");
        LOGGER.info("Test passed: {}", result.getMethod().getMethodName());
        ExtentTestManager.unload();
    }

    /**
     * Marks a test as failed.
     *
     * @param result TestNG result
     */
    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTestManager.getTest().fail(result.getThrowable());
        LOGGER.error("Test failed: {}", result.getMethod().getMethodName(), result.getThrowable());
        ExtentTestManager.unload();
    }

    /**
     * Marks a test as skipped.
     *
     * @param result TestNG result
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.getTest().skip(result.getThrowable());
        LOGGER.warn("Test skipped: {}", result.getMethod().getMethodName());
        ExtentTestManager.unload();
    }

    /**
     * Flushes reports after suite execution.
     *
     * @param context TestNG context
     */
    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getInstance().flush();
        LOGGER.info("Extent report generated.");
    }
}
