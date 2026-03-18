package com.Automation_LexiQA.utils;

import org.testng.Assert;

public class AssertionUtils 
{
	        public static void verifyEquals(String actual, String expected)
	        {
	        Assert.assertEquals(actual, expected, "Validation Failed");
}
}
//Custom assertions - better reporting