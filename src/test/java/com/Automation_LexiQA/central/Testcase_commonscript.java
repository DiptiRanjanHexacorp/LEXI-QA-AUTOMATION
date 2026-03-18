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
			//Rule configuration scenarios
			@Test (priority = 4,groups = "Regression Testing",dependsOnMethods = "validateAddApplicantDocumentPage")
			public void Ruleconfiguration()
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
	}