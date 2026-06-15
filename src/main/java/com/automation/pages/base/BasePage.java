package com.automation.pages.base;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Optional;

import com.automation.utility.ExtentReportsUtility;
import com.salesforce.oauth.SalesforceAuth;

public class BasePage {
	
	//protected WebDriver driver; 
	protected WebDriver driver;
	public static WebDriverWait wait;
	private static Logger mylog = LogManager.getLogger(BasePage.class);
	protected ExtentReportsUtility extentObject=ExtentReportsUtility.getInstance();
	 
	public BasePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebDriver getDriver() {
		return driver;
	}
	
	public void LaunchSalesForceAuth(@Optional("chrome") String browserName) throws InterruptedException {
		String consumerK="{Key}";
		String consumerS="{Value}";
		SalesforceAuth auth=new SalesforceAuth(consumerK, consumerS, false);
	   String url=(auth.start());
	     mylog.info(url);
	    
	     if(driver == null) {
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
				default:mylog.info("Invalid Driver");
				break;
				}
			}
	    PageFactory.initElements(driver, this);
		System.out.println("Launching from Launch salesforce auth ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		}
	
	public void enterText(WebElement ele, String data, String objectName)
	{
		if(ele.isDisplayed())
		{
			ele.clear();
			ele.sendKeys(data);
			mylog.info("data is entred in the "+objectName);
			//extentObject.logTestInfo("data is entred in the "+objectName);
			
		}
		else
		{
			mylog.error(objectName+" is not displayed");
			//extentObject.logTestFailed(objectName+" is not displayed");
		}
	}
	
	public void clickElement(WebElement ele, String objectName)
	{
		if(ele.isEnabled())
		{
			Actions actions=new Actions(driver);
			actions.moveToElement(ele).build().perform();
			ele.click();
			mylog.info(objectName+" is clicked");
			//extentObject.logTestInfo(objectName+" is clicked");
		   
		}
		else
		{
			mylog.error(objectName+" is disabled");
			//extentObject.logTestFailed(objectName+" is disabled");
		}
	}
	
	public  void selectElement(WebElement ele, String objectName)
	{
		if(!ele.isSelected())
		{
			ele.click();
			mylog.info(objectName+" is slected");
			extentObject.logTestInfo(objectName+" is slected");
		}
		else
		{
			mylog.error(objectName+" was already selected");
			extentObject.logTestFailed(objectName+" was already selected");
		}
	}
	
	

	public  void waitForAlertPresent(long timeInSec,String ObjectName)
	{
		//mylog.info(ObjectName+ "waiting for visibility of alert box for maximum of "+timeInSec+ "sec");
		//extentObject.logTestInfo(ObjectName+ "waiting for visibility of alert box for maximum of "+timeInSec+ "sec");
		wait = new WebDriverWait(driver,Duration.ofSeconds(timeInSec));
		wait.until(ExpectedConditions.alertIsPresent());
	}
	
	public void waitForVisiblityOfElement(WebElement ele, long timeInSec, String ObjectName)
	{
		//mylog.info(ObjectName+ "waiting for visibility of WebElement for maximum of "+timeInSec+ "sec");
		//extentObject.logTestInfo(ObjectName+ "waiting for visibility of WebElement for maximum of "+timeInSec+ "sec");
		wait=new WebDriverWait(driver,Duration.ofSeconds(timeInSec));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	public void waitForElementToClickable(WebElement ele, long timeInSec, String ObjectName)
	{
		//mylog.info(ObjectName+ "waiting for visibility of WebElement for maximum of "+timeInSec+ "sec");
		//extentObject.logTestInfo(ObjectName+ "waiting for visibility of WebElement for maximum of "+timeInSec+ "sec");
		//wait=new WebDriverWait(driver,Duration.ofSeconds(timeInSec));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}
	public static void selectText(WebElement ele, String value)
	{
		Select select=new Select(ele);
		select.selectByValue(value);
	}
	
	public static void selectIndex(WebElement ele, int value)
	{
		Select select=new Select(ele);
		select.selectByIndex(value);
	}
	
	public static void selectVisibleText(WebElement ele, String value)
	{
		Select select=new Select(ele);
		select.selectByVisibleText(value);
	}
	
	public static void isElementVisible(WebElement ele, String Value) {
		if(ele.isDisplayed()) {
			//mylog.info(Value +" is displayed");
			//extentObject.logTestInfo(Value +" is displayed");
		}
		else {
			//mylog.error(Value +" not displayed");
			//extentObject.logTestFailed(Value +" not displayed");
		}

	}
	
	public boolean checkMenuItems(List<String> expected, List<WebElement> elements) {
		List<String> elementsTexts = new ArrayList<String>();
		boolean retvalue=false;
			for (WebElement el : elements) {
				elementsTexts.add(el.getText().trim());
				//mylog.info(el.getText());
				//extentObject.logTestInfo(el.getText());
			}
			
			return elementsTexts.equals(expected);
	}
	

}
