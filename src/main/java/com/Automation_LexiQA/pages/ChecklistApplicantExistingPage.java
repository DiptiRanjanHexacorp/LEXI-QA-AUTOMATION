package com.Automation_LexiQA.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ChecklistApplicantExistingPage 
{
	WebDriver driver;
    WebDriverWait wait;

    // Locators)
    By searchField = By.id("example-search-input");
    By applyBtn = By.xpath("//button[text()='Apply']");
    
    // Constructor
    public ChecklistApplicantExistingPage(WebDriver driver) 
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    
    // Actions
    public void refreshPage() 
    {
        driver.navigate().refresh();
    }

    public void searchApplicant(String applicantName) 
    {
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchField));
        search.clear();
        search.sendKeys(applicantName);
    }

    public void clickApply() 
    {
        WebElement apply = wait.until(
                ExpectedConditions.elementToBeClickable(applyBtn));
        apply.click();
    }

    public WebElement getRowByDocName(String docName) 
    {
        By rowLocator = By.xpath("//tr[td[contains(text(),'" + docName + "')]]");
        return wait.until(ExpectedConditions.presenceOfElementLocated(rowLocator));
    }

    public String getDocType(WebElement row) 
    {
        return row.findElement(By.xpath("./td[2]")).getText();
    }

    public String getDocName(WebElement row) 
    {
        return row.findElement(By.xpath("./td[3]")).getText();
    }

    public String getApplicantName(WebElement row) 
    {
        return row.findElement(By.xpath("./td[4]")).getText();
    }
	
}