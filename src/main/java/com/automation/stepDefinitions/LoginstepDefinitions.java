package com.automation.stepDefinitions;

import org.testng.annotations.Test;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;



import com.automation.pages.LoginPage;
import com.automation.pages.UserMenuDropDownPage;
import com.automation.utility.Constants;
import com.automation.utility.ExtentReportsUtility;
import com.automation.utility.PropertiesUtility;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

@Listeners(com.automation.utility.SalesForceListener.class)
public class LoginstepDefinitions {
	LoginPage login;
	
	protected static WebDriver driver;
	public static WebDriverWait wait;
	private static Logger myLog = LogManager.getLogger(LoginstepDefinitions.class);
	protected ExtentReportsUtility extentObject=ExtentReportsUtility.getInstance();
	
	
	public static void GoTourl(String url) throws Exception {
		driver.get(url);
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}

public static void LaunchSalesForceLogin(String browserName) throws Exception {
		
		switch(browserName.toLowerCase()){
			case "chrome":
				driver=new ChromeDriver();
				
			break;
			case "firefox":
				driver=new FirefoxDriver();
			
			break;
			case "ie":
				driver=new InternetExplorerDriver();
				
			break;
			case "safari":
				driver=new SafariDriver();
			
			break;
			case "edge":
				driver=new EdgeDriver();
				
			break;
			//default:mylog.info("Invalid Driver");
			
			
		}
		String url=PropertiesUtility.readDataFromPropertiesFile(Constants.APPLICATION_PROPERTIES, "url");
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//GoTourl(url);
		}

		public static void closeBrowser() throws Exception {
			
			Thread.sleep(3000);
			driver.close();
		}
		@Before
		public static void beforescenario() throws Exception
		{
			//LaunchSalesForceLogin("chrome");
		}
		
		//@After
		public static void afterscenario() throws Exception
		{
			closeBrowser();
		}

	@Given("the url {string}")
	public void the_url(String url) throws Exception {
	
		GoTourl(url);
		
	
	}
	
	
	@When("i enter the username as {string}")
	public void i_enter_the_username_as(String username_data) throws InterruptedException {
	Thread.sleep(3000);
	login.enterUserName(username_data);
	}

	@When("i enter the password as {string}")
	public void i_enter_the_password_as(String password_data) throws InterruptedException {
		Thread.sleep(3000);
		login.enterPassword(password_data);
	}


@When("i land in {string}")
public void i_land_in(String page) {
  if(page.equalsIgnoreCase("loginpage")) 
  {
  login=new LoginPage(driver);
  }
  
}


	@When("i click the login button")
	public void i_click_the_login_button() throws Exception {
	login.clickSubmit();
		Thread.sleep(15000);
	}
	@Given("the sfdcurl {string}")
	public void the_sfdcurl(String url) {
		driver=new ChromeDriver();
	    driver.get(url);
	}

	@When("i entered the username as {string}")
	public void i_entered_the_username_as(String username_data) {
		WebElement username = driver.findElement(By.xpath("//*[@id='username']"));
	   username.sendKeys(username_data);
	
	}

	@When("i entered the password as {string}")
	public void i_entered_the_password_as(String password_data) {
		WebElement password = driver.findElement(By.xpath("//*[@id='password']"));
	password.sendKeys(password_data);	
	  
	}

	@When("i clicked the login button")
	public void i_clicked_the_login_button() throws InterruptedException {
		WebElement submit= driver.findElement(By.xpath("//*[@id='Login']"));
	submit.click();
	 
	Thread.sleep(15000);
	}

// @When("i land in {string}")
//  public void i_land_in(String string) {
//    // Write code here that turns the phrase above into concrete actions
//    throw new io.cucumber.java.PendingException();
//}

	@Then("i should be able to see error message as {string}")
	public void i_should_be_able_to_see_error_message_as(String expected_alertErrorMessage) throws InterruptedException {
		
		WebElement errormessage= driver.findElement(By.xpath("//div[@id='error']"));
		
		String errormessagetext=errormessage.getText();
		
		Assert.assertEquals(errormessagetext,expected_alertErrorMessage );
		
		  Thread.sleep(3000);
		
	}


}

	

