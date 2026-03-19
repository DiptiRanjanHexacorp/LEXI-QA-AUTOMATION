package com.Automation_LexiQA.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader 
{
	    public static String getProperty(String key) 
	    {
        Properties prop = new Properties();
        FileInputStream fis = null;
		try 
		{
			fis = new FileInputStream("src/test/resources/configuration/config_qa_environment.properties");
		} 
		catch (FileNotFoundException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try 
        {
			prop.load(fis);
		} 
        catch (IOException e) 
        {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return prop.getProperty(key);
    }

}
//Reads environment configuration information
//Use cases:URL,Browser,Timeouts,Environment (QA/UAT/PROD)