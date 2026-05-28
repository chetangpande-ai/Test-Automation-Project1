package com.chetanpande.automation.base;

import com.chetanpande.automation.api.ApiClient;
import com.chetanpande.automation.config.ConfigManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;

/**
 * Provides shared API test setup.
 */
public abstract class BaseApiTest {

    protected final Logger logger = LogManager.getLogger(getClass());
    protected ApiClient apiClient;

    /**
     * Initializes the reusable API client before tests execute.
     */
    @BeforeClass(alwaysRun = true)
    public void setUpApiClient() {
        String apiBaseUrl = ConfigManager.getString("apiBaseUrl");
        apiClient = new ApiClient(apiBaseUrl);
        logger.info("Initialized API client for base URL: {}", apiBaseUrl);
    }
}
