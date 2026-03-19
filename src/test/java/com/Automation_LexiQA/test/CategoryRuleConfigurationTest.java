package com.Automation_LexiQA.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.Automation_LexiQA.pages.ApplicantWorkflowPage;
import com.Automation_LexiQA.pages.CategoryRuleConfigurationPage;
import com.Automation_LexiQA_core.BaseTest;

public class CategoryRuleConfigurationTest extends BaseTest
{
	    @Test(priority = 4, groups = "Regression Testing")
	    public void Ruleconfiguration() throws InterruptedException
	    {
	    	ApplicantWorkflowPage page = new ApplicantWorkflowPage(driver);
	        // Click Menu
	        page.clickMenu();
	        
	        CategoryRuleConfigurationPage page_ch = new CategoryRuleConfigurationPage(driver);

	        page_ch.clickMenuDropdown();
	        page_ch.clickCategory();

	        Thread.sleep(3000); // (will improve later using wait)

	        // URL validation
	        String actualUrl = page.getCurrentUrl();
	        String expectedUrl = "http://10.10.20.11:3000/category/list";
	        Assert.assertEquals(actualUrl, expectedUrl);
	        System.out.println("Url validated successfully on the rule configuration page");

	        // Header validation
	        String actualHeader = page_ch.getCategoryHeader();
	        String expectedHeader = "Category";
	        Assert.assertEquals(actualHeader, expectedHeader);
	        System.out.println("Header validated successfully on the rule configuration page");

	        page_ch.clickAddButton();

	        // Create page URL validation
	        String actualUrlCreate = page.getCurrentUrl();
	        String expectedUrlCreate = "http://10.10.20.11:3000/category/create";
	        Assert.assertEquals(actualUrlCreate, expectedUrlCreate);
	        System.out.println("Url validated successfully on the create category page");

	        // Header validation
	        String actualHeaderCreate = page_ch.getCreateHeader();
	        String expectedHeaderCreate = "Create Category";
	        Assert.assertEquals(actualHeaderCreate, expectedHeaderCreate);
	        System.out.println("Header validated successfully on the create category page");

	        page_ch.enterCategoryName("Sponsor");
	        page_ch.enterDescription("This rule is applicable for premium customers");

	        page_ch.clickSave();
	    }
}
