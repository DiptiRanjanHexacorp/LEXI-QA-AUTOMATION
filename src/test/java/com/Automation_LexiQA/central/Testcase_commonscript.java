package com.Automation_LexiQA.central;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
public class Testcase_commonscript 
{
	       //Global declaration of Web Driver Manager
			WebDriver driver=new ChromeDriver();
			
			@Test(description = "Applicant Functional Workflow Test Case",groups = "Regression Testing", priority = 1)
			public void ApplicantWorkflowTestcase()
			{
		      driver.get("http://10.10.20.11:3000/home");
		      System.out.println("The Application is launched successfully");
		      driver.manage().window().maximize();
		      try 
		      {
				Thread.sleep(5000);
			  } 
		      catch (InterruptedException e) 
		      {
				// TODO Auto-generated catch block
				e.printStackTrace();
			  }
		      driver.findElement(By.xpath("//a[@class=\"menu-item\"]")).click();
		      try 
		      {
				Thread.sleep(5000);
			  } 
		      catch (InterruptedException e) 
		      {
				// TODO Auto-generated catch block
				e.printStackTrace();
			  }
		      //Validate the user is redirected to the correct URL http://10.10.20.11:3000/applicant-docments/list
		      String Expected_Urlhome=driver.getCurrentUrl();
		      String Actual_Urlhome= "http://10.10.20.11:3000/applicant-docments/list";
		      Assert.assertEquals(Expected_Urlhome, Actual_Urlhome);
		      System.out.println("Checklist Validation: 01 The Home page: URL is validated successfully");
		      
		      //Validate the user is able to see the applicant documents header in the home page
		      String ExpectedHomePageHeader=driver.findElement(By.xpath("//h5[text()='Applicant Documents']")).getText();
		      String ActualHomePageHeader="Applicant Documents";
		      Assert.assertEquals(ExpectedHomePageHeader, ActualHomePageHeader);
		      System.out.println("Checklist Validation: 02 The Home page: Header is validated successfully");  
		      try 
		        {
				Thread.sleep(5000);
			    } catch (InterruptedException e) 
		        {
				// TODO Auto-generated catch block
				e.printStackTrace();
			    }
			}
			
			  //Validate the Document type, Document name,Applicant name - DDT Approach
			  @DataProvider(name = "checklistData")
			  public Object[][] getChecklistData() 
			  {
			  return new Object[][]
			  {
			            {"H4-EAD", "Hema", "Hema"},
			            {"H4-EAD", "Inthiaz-H4EAD", "Inthiaz"},
			            {"H4-EAD", "Anjanikumari-Renewal", "Anjanikumari"},
			            {"H4-EAD", "Prabhu", "Prabhu"},
			            {"H4-EAD","Nandhini","Nandhini"}
			  };
			  }
			
			@Test(dataProvider = "checklistData",priority = 2,groups = "Regression Testing", dependsOnMethods = "ApplicantWorkflowTestcase" )
			public void validateChecklist(String expectedDocType,String expectedDocName,String expectedApplicantName) 
			{
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    //Refresh page before starting iteration
			    driver.navigate().refresh();
			    //Wait for search field to be visible
			    WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-search-input")));
			    // Clear previous value
			    searchField.clear();
			    //Enter dynamic applicant name
			    searchField.sendKeys(expectedApplicantName);
			    //Click Apply button
			    WebElement applyBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Apply']")));
			    applyBtn.click();
			    //Wait until filtered row appears
			    By rowLocator = By.xpath("//tr[td[contains(text(),'" + expectedDocName + "')]]");
			    WebElement row = wait.until(ExpectedConditions.presenceOfElementLocated(rowLocator));
			    String actualDocType = row.findElement(By.xpath("./td[2]")).getText();
			    String actualDocName = row.findElement(By.xpath("./td[3]")).getText();
			    String actualApplicantName = row.findElement(By.xpath("./td[4]")).getText();

			    //Assertions - Validation
			    Assert.assertEquals(actualDocType, expectedDocType);
			    Assert.assertEquals(actualDocName, expectedDocName);
			    Assert.assertEquals(actualApplicantName, expectedApplicantName);

			    System.out.println("Validation successful for: " + expectedApplicantName);
			    System.out.println("Checklist Validation: 03 The Search Button: Applicant specific details is validated successfully");     
			}
			
			@Test(description = "Add Applicant Document File", priority = 3,groups = "Regression Testing",dependsOnMethods = "validateChecklist")
			public void validateAddApplicantDocumentPage() 
			{

			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    //Click Add Applicant Document button
			    WebElement addApplicantDocument = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class=\"btn btn-add\"])[1]")));
			    addApplicantDocument.click();
			   
			    //Validate URL
			    String actualURL = driver.getCurrentUrl();
			    String expectedURL = "http://10.10.20.11:3000/applicant-docments/create";
			    Assert.assertEquals(actualURL, expectedURL);
			    System.out.println("Checklist Validation: 04 URL validated successfully");
			    
			    //Validate Header
			    WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[text()='Add Applicant Document']")));
			    String actualHeader = header.getText();
			    String expectedHeader = "Add Applicant Document";
			    Assert.assertEquals(actualHeader, expectedHeader);
			    System.out.println("Checklist Validation: 05 Header validated successfully");
			    
			    // Select Type
			    WebElement selectDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("type")));
			    Select select = new Select(selectDropdown);
			    select.selectByVisibleText("H4-EAD");
			    
			    // Fill form fields
			    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("Automation");
			    driver.findElement(By.id("applicantName")).sendKeys("Automate");
			    driver.findElement(By.id("description")).sendKeys("Performing immigration file validation testing");
			    // Upload file
			    WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));
			    String filePath = "C:\\Users\\dipti.ranjandash\\Downloads\\PRIYANKAGOPIH4EAD 1.pdf";
			    fileInput.sendKeys(filePath);
			    System.out.println("PDF uploaded successfully");
			    
			    // Click Submit (important step)
			    driver.findElement(By.xpath("//button[text()='Submit']")).click();
			    try {
					Thread.sleep(4000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}
			//Rule configuration scenarios category creation
			@Test (priority = 4,groups = "Regression Testing",dependsOnMethods = "validateAddApplicantDocumentPage")
			public void Ruleconfiguration_Category()
			{
				driver.findElement(By.xpath("//div[@class=\"menu-item dropdown\"]")).click();
				driver.findElement(By.xpath("//a[text()='Category']")).click();
				try {
					Thread.sleep(3000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				//Url validation
				String actualUrl=driver.getCurrentUrl();
				String expectedUrl="http://10.10.20.11:3000/category/list";
				Assert.assertEquals(actualUrl, expectedUrl);
				System.out.println("Url validated successfully on the rule configurtaion page");
				
				//Header validation
				String actualheader=driver.findElement(By.xpath("//h5[text()='Category']")).getText();
				String expectedheader="Category";
				Assert.assertEquals(actualheader, expectedheader);
				System.out.println("Header validated successfully on the rule configurtaion page");
				
				driver.findElement(By.xpath("//button[@class=\"btn btn-add\"]")).click();
				
				//Url validation on create page
				String actualUrlcreate=driver.getCurrentUrl();
				String expectedUrlcreate="http://10.10.20.11:3000/category/create";
				Assert.assertEquals(actualUrlcreate, expectedUrlcreate);
				System.out.println("Url validated successfully on the create category page");
				
				//Header validation
				String actualheadercreate=driver.findElement(By.xpath("//h5[text()='Create Category']")).getText();
				String expectedheaderceate="Create Category";
				Assert.assertEquals(actualheadercreate, expectedheaderceate);
				System.out.println("Header validated successfully on the create category page");
				driver.findElement(By.xpath("//input[@id=\"categoryName\"]")).sendKeys("Sponsor");
				driver.findElement(By.xpath("//textarea[@id=\"description\"]")).sendKeys("This rule is applicable for premium customers");
				driver.findElement(By.xpath("(//button[@type=\"button\"])[2]")).click();
			}
				//Rule configuration scenarios rule creation
				@Test (priority = 5,groups = "Regression Testing",dependsOnMethods = "Ruleconfiguration_Category")
				public void RuleConfiguration_Rule()
				{
					driver.findElement(By.xpath("//div[@class=\"menu-item dropdown\"]")).click();
					driver.findElement(By.xpath("//a[text()=\"Rules\"]")).click();
					try 
					{
						Thread.sleep(3000);
					} catch (InterruptedException e) 
					{
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					//Url validation
					String actualUrl=driver.getCurrentUrl();
					String expectedUrl="http://10.10.20.11:3000/rules/list";
					Assert.assertEquals(actualUrl, expectedUrl);
					System.out.println("Url validated successfully on the rule configurtaion page for Rules");
					
					//Header validation
					String actualheader=driver.findElement(By.xpath("//h5[text()=\"Rules\"]")).getText();
					String expectedheader="Rules";
					Assert.assertEquals(actualheader, expectedheader);
					System.out.println("Header validated successfully on the rule configurtaion page for Rules");	
					
					driver.findElement(By.xpath("(//button[@class=\"btn btn-add\"])[1]")).click();
					
					//Url validation on create page
					String actualUrlrule=driver.getCurrentUrl();
					String expectedUrlrule="http://10.10.20.11:3000/rules/create";
					Assert.assertEquals(actualUrlrule, expectedUrlrule);
					System.out.println("Url validated successfully on the Rules page");
					
					//Header validation
					String actualheaderrule=driver.findElement(By.xpath("//h5[text()=\"Create New Rule\"]")).getText();
					String expectedheaderrule="Create New Rule";
					Assert.assertEquals(actualheaderrule, expectedheaderrule);
					System.out.println("Header validated successfully on the rule page");
					
					driver.findElement(By.xpath("//input[@id=\"ruleName\"]")).sendKeys("Vacation");
					driver.findElement(By.xpath("//input[@id=\"description\"]")).sendKeys("This rule is for vacation");
					WebElement priority=driver.findElement(By.xpath("//select[@id=\"priority\"]"));
					priority.click();
					Select s=new Select(priority);
					s.selectByVisibleText("1");
				    WebElement severity=driver.findElement(By.xpath("//select[@id=\"severity\"]"));
				    severity.click();
				    Select s1=new Select(severity);
				    s1.selectByVisibleText("High");
				    WebElement category=driver.findElement(By.xpath("//select[@id=\"categoryId\"]"));
				    category.click();
				    Select s2=new Select(category);
				    s2.selectByVisibleText("Sponsor");
				    WebElement type= driver.findElement(By.xpath("//select[@id=\"type\"]"));
				    type.click();
				    Select s3=new Select(type);
				    s3.selectByVisibleText("Non-standard");
				    driver.findElement(By.xpath("//textarea[@id=\"prompt\"]")).
				    sendKeys("Step 1: Presence Check\r\n"
				    		+ "Requirement: The Vacation Start Date and End Date fields must not be empty or null.\r\n"
				    		+ "Violation:\r\n"
				    		+ "\r\n"
				    		+ "If Start Date is missing → set violated: true and reason: \"Vacation Start Date is missing\"\r\n"
				    		+ "\r\n"
				    		+ "If End Date is missing → set violated: true and reason: \"Vacation End Date is missing\"\r\n"
				    		+ "\r\n"
				    		+ "Step 2: Format & Component Validation\r\n"
				    		+ "Target Format: MM/DD/YYYY (8 digits with separators)\r\n"
				    		+ "\r\n"
				    		+ "Logical Constraints:\r\n"
				    		+ "\r\n"
				    		+ "Month (MM): Must be between 01 and 12\r\n"
				    		+ "\r\n"
				    		+ "Day (DD): Must be valid for the specific month and year (consider leap years)\r\n"
				    		+ "\r\n"
				    		+ "Year (YYYY): Must be a 4-digit numeric value\r\n"
				    		+ "\r\n"
				    		+ "Violation:\r\n"
				    		+ "\r\n"
				    		+ "If either Start Date or End Date format is incorrect → set violated: true and reason: \"Invalid date format\"\r\n"
				    		+ "\r\n"
				    		+ "If date is logically invalid (e.g., 02/30/2025) → set violated: true and reason: \"Invalid calendar date\"\r\n"
				    		+ "\r\n"
				    		+ "Step 3: Date Range Validation\r\n"
				    		+ "Requirement: Vacation Start Date must be less than or equal to End Date\r\n"
				    		+ "\r\n"
				    		+ "Violation:\r\n"
				    		+ "\r\n"
				    		+ "If Start Date > End Date → set violated: true and reason: \"Start Date cannot be after End Date\"\r\n"
				    		+ "\r\n"
				    		+ "Step 4: Past Date Restriction (Optional based on policy)\r\n"
				    		+ "Requirement: Vacation Start Date should not be in the past (compared to current date)\r\n"
				    		+ "\r\n"
				    		+ "Violation:\r\n"
				    		+ "\r\n"
				    		+ "If Start Date is before today → set violated: true and reason: \"Vacation cannot start in the past\"\r\n"
				    		+ "\r\n"
				    		+ "Step 5: Maximum Duration Validation\r\n"
				    		+ "Requirement: Vacation duration must not exceed allowed limit (e.g., 30 days)\r\n"
				    		+ "\r\n"
				    		+ "Violation:\r\n"
				    		+ "\r\n"
				    		+ "If duration > allowed limit → set violated: true and reason: \"Vacation exceeds maximum allowed duration\"\r\n"
				    		+ "\r\n"
				    		+ "Step 6: Overlapping Vacation Check\r\n"
				    		+ "Requirement: Vacation dates must not overlap with existing approved leaves\r\n"
				    		+ "\r\n"
				    		+ "Violation:\r\n"
				    		+ "\r\n"
				    		+ "If overlapping detected → set violated: true and reason: \"Vacation dates overlap with existing leave\"\r\n"
				    		+ "\r\n"
				    		+ "Step 7: Weekend/Holiday Rule (Optional)\r\n"
				    		+ "Requirement: Vacation should follow company rules regarding weekends/holidays\r\n"
				    		+ "\r\n"
				    		+ "Violation:\r\n"
				    		+ "\r\n"
				    		+ "If rules are violated → set violated: true and reason: \"Vacation includes restricted days (weekends/holidays)\"");
				    
				    driver.findElement(By.xpath("//button[text()=\"Submit\"]")).click();
				    }
				
				//Rule configuration scenarios Rule groups creation
				@Test (priority = 6,groups = "Regression Testing",dependsOnMethods = "RuleConfiguration_Rule")
				public void RuleConfiguration_RuleGroups()
				{
					driver.findElement(By.xpath("//div[@class=\"menu-item dropdown\"]")).click();
					driver.findElement(By.xpath("//a[text()=\"Rule Groups\"]")).click();
					try 
					{
						Thread.sleep(3000);
					} catch (InterruptedException e) 
					{
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					//Url validation
					String actualUrl=driver.getCurrentUrl();
					String expectedUrl="http://10.10.20.11:3000/rule-group/list";
					Assert.assertEquals(actualUrl, expectedUrl);
					System.out.println("Url validated successfully on the rule configurtaion page for Rule Groups");
					
					//Header validation
					String actualheader=driver.findElement(By.xpath("//h5[text()=\"Rule Groups\"]")).getText();
					String expectedheader="Rule Groups";
					Assert.assertEquals(actualheader, expectedheader);
					System.out.println("Header validated successfully on the rule configurtaion page for Rule Groups");	
					
					driver.findElement(By.xpath("//button[@class=\"btn btn-add\"]")).click();
					
					//Url validation on create page
					String actualUrlrule=driver.getCurrentUrl();
					String expectedUrlrule="http://10.10.20.11:3000/rule-group/create";
					Assert.assertEquals(actualUrlrule, expectedUrlrule);
					System.out.println("Url validated successfully on the Rules page");
					
					//Header validation
					String actualheaderrule=driver.findElement(By.xpath("//h5[text()=\"Create Rule Group\"]")).getText();
					String expectedheaderrule="Create Rule Group";
					Assert.assertEquals(actualheaderrule, expectedheaderrule);
					System.out.println("Header validated successfully on the rule page");
					
					driver.findElement(By.xpath("//input[@id=\"ruleName\"]")).sendKeys("H1-EAD");
					driver.findElement(By.xpath("//textarea[@id=\"description\"]")).sendKeys("Trial prupose");
					driver.findElement(By.xpath("//button[text()=\"Submit\"]")).click();
			}
}