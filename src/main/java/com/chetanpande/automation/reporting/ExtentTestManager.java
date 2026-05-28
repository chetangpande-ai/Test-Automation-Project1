package com.chetanpande.automation.reporting;

import com.aventstack.extentreports.ExtentTest;

/**
 * Stores Extent test nodes per executing thread.
 */
public final class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> EXTENT_TEST = new ThreadLocal<>();

    private ExtentTestManager() {
        // Utility class.
    }

    /**
     * Creates and stores a report node.
     *
     * @param testName test method name
     * @param description test description
     */
    public static void createTest(String testName, String description) {
        EXTENT_TEST.set(ExtentManager.getInstance().createTest(testName, description));
    }

    /**
     * Returns the current report node.
     *
     * @return Extent test node
     */
    public static ExtentTest getTest() {
        ExtentTest extentTest = EXTENT_TEST.get();
        if (extentTest == null) {
            throw new IllegalStateException("Extent test is not initialized for the current thread.");
        }
        return extentTest;
    }

    /**
     * Clears the current thread report node.
     */
    public static void unload() {
        EXTENT_TEST.remove();
    }
}
