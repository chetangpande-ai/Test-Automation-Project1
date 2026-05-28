package com.chetanpande.automation.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.chetanpande.automation.config.ConfigManager;
import java.nio.file.Path;

/**
 * Creates and owns the ExtentReports singleton.
 */
public final class ExtentManager {

    private static final ExtentReports EXTENT_REPORTS = createInstance();

    private ExtentManager() {
        // Utility class.
    }

    /**
     * Returns the shared ExtentReports instance.
     *
     * @return report instance
     */
    public static ExtentReports getInstance() {
        return EXTENT_REPORTS;
    }

    private static ExtentReports createInstance() {
        String reportPath = ConfigManager.getString("extentReportPath", "test-output/ExtentReport.html");
        ExtentSparkReporter reporter = new ExtentSparkReporter(Path.of(reportPath).toString());
        reporter.config().setDocumentTitle("User Management Automation Report");
        reporter.config().setReportName("User Management CRUD Suite");

        ExtentReports extentReports = new ExtentReports();
        extentReports.attachReporter(reporter);
        extentReports.setSystemInfo("Framework", "Java Maven TestNG");
        extentReports.setSystemInfo("API Base URL", ConfigManager.getString("apiBaseUrl"));
        return extentReports;
    }
}
