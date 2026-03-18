package com.Automation_LexiQA.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddApplicantDocumentPage 
{
	    WebDriver driver;
	    WebDriverWait wait;

	    // Locators
	    By addApplicantBtn = By.xpath("(//button[@class=\"btn btn-add\"])[1]");
	    By header = By.xpath("//h5[text()='Add Applicant Document']");
	    By typeDropdown = By.id("type");
	    By nameField = By.id("name");
	    By applicantNameField = By.id("applicantName");
	    By descriptionField = By.id("description");
	    By fileUpload = By.xpath("//input[@type='file']");
	    By submitBtn = By.xpath("//button[text()='Submit']");
	    
	    // Constructor
	    public AddApplicantDocumentPage(WebDriver driver) 
	    {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    }

	    // Actions

	    public void clickAddApplicantDocument() 
	    {
	        wait.until(ExpectedConditions.elementToBeClickable(addApplicantBtn)).click();
	    }

	    public String getCurrentUrl() 
	    {
	        return driver.getCurrentUrl();
	    }

	    public String getHeaderText() 
	    {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(header)).getText();
	    }

	    public void selectType(String type) 
	    {
	        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(typeDropdown));
	        Select select = new Select(dropdown);
	        select.selectByVisibleText(type);
	    }

	    public void enterName(String name) 
	    {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
	    }

	    public void enterApplicantName(String applicantName) 
	    {
	        driver.findElement(applicantNameField).sendKeys(applicantName);
	    }

	    public void enterDescription(String description) 
	    {
	        driver.findElement(descriptionField).sendKeys(description);
	    }

	    public void uploadFile(String filePath) 
	    {
	        WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(fileUpload));
	        fileInput.sendKeys(filePath);
	    }

	    public void clickSubmit() 
	    {
	        driver.findElement(submitBtn).click();
	    }
    
}