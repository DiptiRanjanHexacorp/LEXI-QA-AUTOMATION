package com.Automation_LexiQA.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.Automation_LexiQA.pages.ApplicantWorkflowPage;
import com.Automation_LexiQA.utils.LoggerUtils;
import com.Automation_LexiQA_core.BaseTest;

public class ApplicantWorkflowTest extends BaseTest
{
	    @Test(description = "Applicant Functional Workflow Test Case", groups = "Regression Testing", priority = 1)
	    public void ApplicantWorkflowTestcase()
	    {
	        LoggerUtils.info("Starting Applicant Workflow Test");

	        // Initialize Page Object
	        ApplicantWorkflowPage page = new ApplicantWorkflowPage(driver);

	        try 
	        {
	            Thread.sleep(5000);
	        } 
	        catch (InterruptedException e) 
	        {
	            e.printStackTrace();
	        }

	        // Click Menu
	        page.clickMenu();
	        LoggerUtils.info("Clicked on Applicant Menu");

	        try 
	        {
	            Thread.sleep(5000);
	        } 
	        catch (InterruptedException e) 
	        {
	            e.printStackTrace();
	        }

	        //URL Validation
	        String expectedUrl = page.getCurrentUrl();
	        String actualUrl = "http://10.10.20.11:3000/applicant-docments/list";
	        Assert.assertEquals(expectedUrl, actualUrl);
	        LoggerUtils.info("Checklist Validation: URL validated successfully");

	        //Header Validation
	        String expectedHeader = page.getHeaderText();
	        String actualHeader = "Applicant Documents";
	        Assert.assertEquals(expectedHeader, actualHeader);
	        LoggerUtils.info("Checklist Validation: Header validated successfully");

	        try 
	        {
	            Thread.sleep(5000);
	        } 
	        catch (InterruptedException e) 
	        {
	            e.printStackTrace();
	        }

	        LoggerUtils.info("Applicant Workflow Test Completed Successfully");
	    }
}