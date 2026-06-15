package com.automation.pages;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;


import com.automation.base.BaseSalesForce;
import com.automation.pages.base.BasePage;
import com.automation.utility.ExtentReportsUtility;

public class LeadPage extends BasePage{
	private static Logger mylog =  LogManager.getLogger(LeadPage.class);	
	//protected ExtentReportsUtility extentObject=ExtentReportsUtility.getInstance();
	protected WebDriver driver;
	@FindBy(xpath="//*[@id='Lead_Tab']")
	WebElement switchToLeads;
	
	@FindBy(xpath="//*[@id='fcf']")
	WebElement switchToleadView;
	
	public LeadPage(WebDriver driver)
	{
		//PageFactory.initElements(driver, this);
		super(driver);
	}
	
	public void switchToLeads() {
		
		clickElement(switchToLeads,"Leads Tab");
	}


//	@Test
//	public  void testcase20() throws Exception {
//		WebElement switchToLeads = driver.findElement(By.xpath("//*[@id='Lead_Tab']"));
//		mylog.info(switchToLeads.isDisplayed());
//	
//		clickElement(switchToLeads,"Leads Tab");
//	    mylog.info("Lead Tab is Opened");
//	    extentObject.logTestInfo("Lead tab is opened successfully");
//			 
//		 }
//	
//		@Test
		public void testcase21() {
			
			//WebElement switchToleadView = driver.findElement(By.id("fcf"));
			mylog.info(switchToleadView .isDisplayed());
		
			clickElement(switchToleadView,"lead View");
			
			 
			 
			 		 
					 
			 }
		public void leadview()
		{
			//WebElement switchToleadView = driver.findElement(By.id("fcf"));
			Select select = new Select(switchToleadView );
			 List<WebElement> options = select.getOptions();
			
			 for(WebElement option:options) {
				
				 mylog.info(option.getText());
				 extentObject.logTestInfo("Lead View shows as expected");
			 }
		}
//@Test
//public  void testcase22() throws Exception {
//
//	WebElement switchToLeads = driver.findElement(By.xpath("//*[@id='Lead_Tab']"));
//	mylog.info(switchToLeads.isDisplayed());
//
//	clickElement(switchToLeads,"Leads Tab");
//    mylog.info("Lead Tab is Opened");
//	
//	WebElement switchToleadView = driver.findElement(By.id("fcf"));
//	mylog.info(switchToleadView .isDisplayed());
//
//	clickElement(switchToleadView,"lead View");
//	
//	 Select select = new Select(switchToleadView );
//	 select.selectByVisibleText("My Unread Leads");
//	 WebElement switchToGoBtn = driver.findElement(By.name("go"));
//	
//	 clickElement(switchToGoBtn,"Go Button");
//	 mylog.info("Unread Leads are displayed");
//	 Thread.sleep(2000);
//	 
//	 WebElement switchToUser = driver.findElement(By.xpath("//div[@id='userNavButton']"));
//	
//	 clickElement(switchToUser,"User profile");
//	 
//	 Thread.sleep(1000);
//	 WebElement switchToLogout = driver.findElement(By.xpath("//a[text()='Logout']"));
//	 clickElement(switchToLogout,"Log out ");
//	 
//	 LaunchSalesForceAuth("chrome");
//	 
//	
//		Thread.sleep(2000);
//		switchToLeads = driver.findElement(By.xpath("//*[@id='Lead_Tab']"));
//		clickElement(switchToLeads,"Leads Tab");
//		//mylog.info(switchToLeads.isDisplayed()+"  Lead tab clicked");
//	    mylog.info("Lead Tab is Opened");
//	    extentObject.logTestpassed("Logout and Log in Successfully , Lead Tab opened");
//	    Thread.sleep(2000);
//		switchToGoBtn = driver.findElement(By.name("go"));
//		clickElement(switchToGoBtn,"Go Button");
//			 
//	 }
//
//@Test
//public  void testcase23() throws Exception {
//	WebElement switchToLeads = driver.findElement(By.xpath("//*[@id='Lead_Tab']"));
//	mylog.info(switchToLeads.isDisplayed());;
//	clickElement(switchToLeads,"Leads Tab");
//    mylog.info("Lead Tab is Opened");
//	
//	WebElement switchToleadView = driver.findElement(By.id("fcf"));
//	mylog.info(switchToleadView .isDisplayed()+"  Lead View tab clicked");
//	 Select select = new Select(switchToleadView);
//	 select.selectByVisibleText("Today's Leads");
//	 WebElement switchToGoBtn = driver.findElement(By.name("go"));
//	 
//	clickElement(switchToGoBtn,"Go Button");
//	 mylog.info("Today's Leads are displayed");
//	 extentObject.logTestInfo("Todays Lead View displayed ");
//	 
//			 
//	 }
//
//@Test
//public  void testcase24() throws Exception {
//
//	WebElement switchToLeads = driver.findElement(By.xpath("//*[@id='Lead_Tab']"));
//	mylog.info(switchToLeads.isDisplayed());
//	clickElement(switchToLeads,"Leads Tab");
//    mylog.info("Lead Tab is Opened");
//    extentObject.logTestInfo("Lead Tab opened");
//
//	WebElement switchToLead = driver.findElement(By.xpath("//input[@name='new']"));
//
//	clickElement(switchToLead,"Create New Lead");
//
//	WebElement Leadname = driver.findElement(By.xpath("//input[@name='name_lastlea2']"));
//	enterText(Leadname, "CP", "Last Name");
//	WebElement LeadCompanyname = driver.findElement(By.xpath("//input[@name='lea3']"));
//	enterText(LeadCompanyname, "Tech", "Company Name");
//	WebElement LeadStatus = driver.findElement(By.xpath("//select[@id='lea13']"));
//	Select select=new Select(LeadStatus);
//	select.selectByVisibleText("Working - Contacted");
//	
//	WebElement clickToSave = driver.findElement(By.xpath("//*[@id='bottomButtonRow']/input[1]"));
//
//	clickElement(clickToSave,"Save");
//	
//	mylog.info("New Lead is Created");
//	 extentObject.logTestpassed("New Lead Created");
//			 
//	 }
}
