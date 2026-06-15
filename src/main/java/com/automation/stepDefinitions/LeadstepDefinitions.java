package com.automation.stepDefinitions;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


import com.automation.base.BaseSalesForce;
import com.automation.base.BaseTest;
import com.automation.pages.LeadPage;
import com.automation.pages.UserMenuDropDownPage;
import com.automation.test.LeadTest;
import com.automation.utility.DriverManager;
import com.automation.utility.ExtentReportsUtility;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LeadstepDefinitions extends BaseStepDefinition{
	//WebDriver driver;

	LeadPage leadpage=new LeadPage(driver());
	private static Logger mylog =  LogManager.getLogger(LeadstepDefinitions.class);	
	//protected ExtentReportsUtility extentObject=ExtentReportsUtility.getInstance();
	
//	@Test
//	public  void testcase20() throws Exception {
//		LeadPage LPTest=new LeadPage(driver);
//		LPTest.switchToLeads();
//	    mylog.info("Lead Tab is Opened");
//	    extentObject.logTestInfo("Lead tab is opened successfully");
//			 
//		 }

	
	@When("User clicks on the Leads tab")
	public void user_clicks_on_the_leads_tab() {
	    // Write code here that turns the phrase above into concrete actions
		
		leadpage.switchToLeads();
	    mylog.info("Lead Tab is Opened");
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Leads page should be displayed successfully")
	public void leads_page_should_be_displayed_successfully() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	
	@When("User opens the Lead View dropdown")
	public void user_opens_the_lead_view_dropdown() {
	    // Write code here that turns the phrase above into concrete actions
		leadpage.testcase21();
	    throw new io.cucumber.java.PendingException();
	}

	@Then("All available Lead View options should be displayed")
	public void all_available_lead_view_options_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		leadpage.leadview();
	    throw new io.cucumber.java.PendingException();
	}

	@When("User selects {string} from the Lead View dropdown")
	public void user_selects_from_the_lead_view_dropdown(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@When("User clicks the Go button")
	public void user_clicks_the_go_button() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Today's Leads should be displayed")
	public void today_s_leads_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

//		@Test
//		public  void testcase21() throws Exception {
//		
//			WebElement switchToLeads = driver.findElement(By.xpath("//*[@id='Lead_Tab']"));
//			mylog.info(switchToLeads.isDisplayed());
//		
//			clickElement(switchToLeads,"Leads Tab");
//		    mylog.info("Lead Tab is Opened");
//			
//			WebElement switchToleadView = driver.findElement(By.id("fcf"));
//			mylog.info(switchToleadView .isDisplayed());
//		
//			clickElement(switchToleadView,"lead View");
//			
//			 Select select = new Select(switchToleadView );
//			 List<WebElement> options = select.getOptions();
//			
//			 for(WebElement option:options) {
//				
//				 mylog.info(option.getText());
//				 extentObject.logTestInfo("Lead View shows as expected");
//			 }
//			 		 
//					 
//			 }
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
