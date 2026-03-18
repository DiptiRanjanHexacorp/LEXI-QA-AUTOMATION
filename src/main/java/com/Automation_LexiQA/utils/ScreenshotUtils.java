package com.Automation_LexiQA.utils;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.Automation_LexiQA_core.BaseTest;

public class ScreenshotUtils extends BaseTest 
{
    public static String captureScreenshot(String testName) 
    {
        File dir = new File("screenshots");
        if (!dir.exists()) 
        {
            dir.mkdir();
        }

        String path = "screenshots/" + testName + "_" + System.currentTimeMillis() + ".png";

        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        try 
        {
            FileUtils.copyFile(src, new File(path));
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }

        return path;
    }
}