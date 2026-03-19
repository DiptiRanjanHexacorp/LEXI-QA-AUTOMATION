package com.Automation_LexiQA.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategoryRuleConfigurationPage
{
	WebDriver driver;
	// Locators
    private By menuDropdown = By.xpath("//div[@class=\"menu-item dropdown\"]");
    private By categoryLink = By.xpath("//a[text()='Category']");
    private By categoryHeader = By.xpath("//h5[text()='Category']");
    private By addButton = By.xpath("//button[@class=\"btn btn-add\"]");
    private By createHeader = By.xpath("//h5[text()='Create Category']");
    private By categoryName = By.xpath("//input[@id=\"categoryName\"]");
    private By description = By.xpath("//textarea[@id=\"description\"]");
    private By saveButton = By.xpath("(//button[@type=\"button\"])[2]");
    
    // Constructor
    public CategoryRuleConfigurationPage(WebDriver driver) 
    {
        this.driver = driver;
    }

    // Actions
    public void clickMenuDropdown() 
    {
        driver.findElement(menuDropdown).click();
    }

    public void clickCategory() 
    {
        driver.findElement(categoryLink).click();
    }

    public String getCurrentUrl() 
    {
        return driver.getCurrentUrl();
    }

    public String getCategoryHeader() 
    {
        return driver.findElement(categoryHeader).getText();
    }

    public void clickAddButton() 
    {
        driver.findElement(addButton).click();
    }

    public String getCreateHeader() 
    {
        return driver.findElement(createHeader).getText();
    }

    public void enterCategoryName(String name) 
    {
        driver.findElement(categoryName).sendKeys(name);
    }

    public void enterDescription(String desc) 
    {
        driver.findElement(description).sendKeys(desc);
    }

    public void clickSave() 
    {
        driver.findElement(saveButton).click();
    }
}