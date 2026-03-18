package com.Automation_LexiQA.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ApplicantWorkflowPage 
{
	    WebDriver driver;
	    
	    // Locators
		By menuItem = By.xpath("//a[@class=\"menu-item\"]");
		By header = By.xpath("//h5[text()='Applicant Documents']");
		 
	    // Constructor
	    public ApplicantWorkflowPage(WebDriver driver) 
	    {
	        this.driver = driver;
	    }

	    // Actions
	    public void launchApplication(String url) 
	    {
	        driver.get(url);
	        driver.manage().window().maximize();
	    }

	    public void clickMenu() 
	    {
	        driver.findElement(menuItem).click();
	    }

	    public String getCurrentUrl() 
	    {
	        return driver.getCurrentUrl();
	    }

	    public String getHeaderText() 
	    {
	        return driver.findElement(header).getText();
	    }
   
}