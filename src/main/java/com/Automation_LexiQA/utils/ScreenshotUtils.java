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
		        String basePath = ExtentManager.getReportFolderPath() + "/Failed_Screenshots/";
		        new File(basePath).mkdirs(); // create folder if not exists

		        String filePath = basePath + testName + "_" + System.currentTimeMillis() + ".png";
		        try 
		        {
		            TakesScreenshot ts = (TakesScreenshot) driver;
		            File source = ts.getScreenshotAs(OutputType.FILE);
		            File destination = new File(filePath);
		            FileUtils.copyFile(source, destination);
		        } 
		        catch (IOException e) 
		        {
		            e.printStackTrace();
		        }

		        return filePath;
		    }
}