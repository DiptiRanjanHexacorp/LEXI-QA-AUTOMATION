package com.Automation_LexiQA_core;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.Automation_LexiQA.utils.ConfigReader;
import com.Automation_LexiQA.utils.DriverFactory;
import com.Automation_LexiQA.utils.LoggerUtils;

public class BaseTest 
{
	public static WebDriver driver;

    @BeforeMethod
    public void setUp() 
    {
        LoggerUtils.info("Initializing test setup");

        // Read configuration
        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("app.url");
        String maximize = ConfigReader.getProperty("window.maximize");

        // Initialize driver
        driver = DriverFactory.initDriver(browser);

        // Launch URL
        driver.get(url);

        // Maximize window
        if ("true".equalsIgnoreCase(maximize)) 
        {
            driver.manage().window().maximize();
        }

        LoggerUtils.info("Application launched: " + url);
    }

    @AfterMethod
    public void tearDown()
    {
        if (driver != null) 
        {
            driver.quit();
            LoggerUtils.info("Browser closed successfully");
        }
    }
}