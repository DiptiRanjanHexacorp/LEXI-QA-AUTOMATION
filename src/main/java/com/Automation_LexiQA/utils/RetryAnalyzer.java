package com.Automation_LexiQA.utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer
{
	    int count = 0;
	    int maxReTry = 2;

	    public boolean retry(ITestResult result) 
	    {
	            if(count < maxReTry) 
	            {
	            count++;
	            return true;
	        }
	        return false;
	    }
}
//Retry failed tests automatically two time it will execute