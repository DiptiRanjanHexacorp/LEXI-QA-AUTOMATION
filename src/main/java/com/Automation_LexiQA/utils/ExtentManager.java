package com.Automation_LexiQA.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager 
{
    private static ExtentReports extent;
    private static String reportFolderPath;

    public static ExtentReports getInstance() 
    {
        if (extent == null) 
        {
            String env = "QA";
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());

            reportFolderPath = System.getProperty("user.dir") + "/reports/" + env + "_" + timestamp;

            String reportPath = reportFolderPath + "/ExtentReport.html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

            //UI Customization code
            spark.config().setDocumentTitle("LexiQA Automation Report");
            spark.config().setReportName("Test Execution Report - " + timestamp);
            //spark.config().setTheme(Theme.DARK);
            spark.config().setEncoding("utf-8");
            spark.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            //System Execution Info code
            extent.setSystemInfo("Tester", "Dipti Ranjan Dash");
            extent.setSystemInfo("Environment", env);
            extent.setSystemInfo("Execution Time", timestamp);
            extent.setSystemInfo("Framework", "Hybrid (POM + TestNG)");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Build Version", "1.0.0");
            extent.setSystemInfo("Project", "LexiQA Immigration Automation");
        }
        return extent;
    }

    public static String getReportFolderPath() 
    {
        return reportFolderPath;
    }
}