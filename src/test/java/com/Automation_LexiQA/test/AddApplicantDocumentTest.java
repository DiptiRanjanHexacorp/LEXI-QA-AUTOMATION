package com.Automation_LexiQA.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.Automation_LexiQA.pages.AddApplicantDocumentPage;
import com.Automation_LexiQA.pages.ApplicantWorkflowPage;
import com.Automation_LexiQA.utils.LoggerUtils;
import com.Automation_LexiQA_core.BaseTest;

public class AddApplicantDocumentTest extends BaseTest
{
	@Test(description = "Add Applicant Document File", priority = 3,groups = "Regression Testing")
		public void validateAddApplicantDocumentPage() 
		{
		    LoggerUtils.info("Starting Add Applicant Document Test");
		    ApplicantWorkflowPage page = new ApplicantWorkflowPage(driver);
	        // Click Menu
	        page.clickMenu();
		    AddApplicantDocumentPage page_check = new AddApplicantDocumentPage(driver);

		    // Click Add Button
		    page_check.clickAddApplicantDocument();
		    try {
				Thread.sleep(4000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		    // URL Validation
		    String actualURL = page.getCurrentUrl();
		    String expectedURL = "http://10.10.20.11:3000/applicant-docments/create";
		    Assert.assertEquals(actualURL, expectedURL);
		    LoggerUtils.info("Checklist Validation: URL validated successfully");

		    // Header Validation
		    /*String actualHeader = page.getHeaderText();
		    String expectedHeader = "Add Applicant Document";
		    Assert.assertEquals(actualHeader, expectedHeader);
		    LoggerUtils.info("Checklist Validation: Header validated successfully");*/

		    // Fill Form
		    page_check.selectType("H4-EAD");
		    page_check.enterName("Automation");
		    page_check.enterApplicantName("Automate");
		    page_check.enterDescription("Performing immigration file validation testing");

		    // Upload File
		    String filePath = "C:\\Users\\dipti.ranjandash\\Downloads\\PRIYANKAGOPIH4EAD 1.pdf";
		    page_check.uploadFile(filePath);
		    LoggerUtils.info("PDF uploaded successfully");

		    // Submit
		    page_check.clickSubmit();

		    try 
		    {
		        Thread.sleep(4000); // can replace later with wait
		    } 
		    catch (InterruptedException e) 
		    {
		        e.printStackTrace();
		    }

		    LoggerUtils.info("Add Applicant Document Test Completed Successfully");
    
}
}