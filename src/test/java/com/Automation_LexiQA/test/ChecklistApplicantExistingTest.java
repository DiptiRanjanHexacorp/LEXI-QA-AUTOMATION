package com.Automation_LexiQA.test;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation_LexiQA.pages.ApplicantWorkflowPage;
import com.Automation_LexiQA.pages.ChecklistApplicantExistingPage;
import com.Automation_LexiQA.utils.LoggerUtils;
import com.Automation_LexiQA_core.BaseTest;

public class ChecklistApplicantExistingTest extends BaseTest
{
	//DataProvider
    @DataProvider(name = "checklistData")
    public Object[][] getChecklistData() 
    {
        return new Object[][]
        {
            {"H4-EAD", "Hema", "Hema"},
            {"H4-EAD", "Inthiaz-H4EAD", "Inthiaz"},
            {"H4-EAD", "Anjanikumari-Renewal", "Anjanikumari"},
            {"H4-EAD", "Prabhu", "Prabhu"},
            {"H4-EAD", "Nandhini", "Nandhini"}
        };
    }

    //Test Method
    @Test(dataProvider = "checklistData",priority = 2, groups = "Regression Testing")
    public void validateChecklist(String expectedDocType,String expectedDocName,String expectedApplicantName) 
    {
        LoggerUtils.info("Starting validation for: " + expectedApplicantName);
        ApplicantWorkflowPage page = new ApplicantWorkflowPage(driver);
        // Click Menu
        page.clickMenu();
        ChecklistApplicantExistingPage page_chk = new ChecklistApplicantExistingPage(driver);
        // Refresh page
        //page_chk.refreshPage();

        // Search + Apply
        page_chk.searchApplicant(expectedApplicantName);
        page_chk.clickApply();

        // Get row dynamically
        WebElement row = page_chk.getRowByDocName(expectedDocName);

        String actualDocType = page_chk.getDocType(row);
        String actualDocName = page_chk.getDocName(row);
        String actualApplicantName = page_chk.getApplicantName(row);

        // Assertions
        Assert.assertEquals(actualDocType, expectedDocType);
        Assert.assertEquals(actualDocName, expectedDocName);
        Assert.assertEquals(actualApplicantName, expectedApplicantName);

        LoggerUtils.info("Validation successful for: " + expectedApplicantName);
        System.out.println("Checklist Validation: Applicant details validated successfully");
	
}
}