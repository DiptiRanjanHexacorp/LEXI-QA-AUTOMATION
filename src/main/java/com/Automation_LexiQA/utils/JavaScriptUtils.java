package com.Automation_LexiQA.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtils 
{
	public static void clickByJS(WebDriver driver, WebElement element) 
	{
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
}
}
//Handle tricky UI issues