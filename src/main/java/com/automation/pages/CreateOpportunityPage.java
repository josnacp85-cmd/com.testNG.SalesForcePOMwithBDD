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

public class CreateOpportunityPage extends BasePage{
	private static Logger mylog =  LogManager.getLogger(CreateOpportunityPage.class);	
	protected ExtentReportsUtility extentObject=ExtentReportsUtility.getInstance();
	
	@FindBy(xpath="//*[@id='Opportunity_Tab']") WebElement switchToOpportunities;
	
	@FindBy(id="fcf") WebElement switchToOpprView;
	
	
	
	
	public CreateOpportunityPage(WebDriver driver)
	{
		//PageFactory.initElements(driver, this);
		super(driver);
	}
	
	public void switchToOpportunities()
	{
		clickElement(switchToOpportunities,"Opportunities Button");	
	}
	
	public void switchToOpprView()
	{
		clickElement(switchToOpprView," Opportunities View Button");	
	}
	public List<WebElement> getOpportunityViewOptions() {
	    Select select = new Select(switchToOpprView);
	    return select.getOptions();
	    
	}
	
//	@Test
//	public  void testcase15() throws Exception {
//		
//		WebElement switchToOpportunities = driver.findElement(By.xpath("//*[@id='Opportunity_Tab']"));
//		mylog.info("Opportunities tab clicked");
//		
//		clickElement(switchToOpportunities,"Opportunities Button");
//		
//		WebElement switchToOpprView = driver.findElement(By.id("fcf"));
//		mylog.info(switchToOpprView.isDisplayed()+"  Opportunities View tab clicked");
//	
//		clickElement(switchToOpprView,"Opportunities View Button");
//		
//		 Select select = new Select(switchToOpprView);
//		 List<WebElement> options = select.getOptions();
//		 mylog.info(options);
//		 
//		 for(WebElement option:options) {
//			
//			 mylog.info(option.getText());
//			 extentObject.logTestInfo("Opportunities View  shows as expected");
//		 }
//		 
//
//				 
//		 }
//@Test
//	public  void testcase16() throws Exception {
//	
//		WebElement switchToOpportunities = driver.findElement(By.xpath("//*[@id='Opportunity_Tab']"));
//		mylog.info(switchToOpportunities.isDisplayed()+"  Opportunities tab clicked");
//		clickElement(switchToOpportunities,"Opportunities Button");
//		
//		WebElement switchToNewOpt = driver.findElement(By.xpath("//input[@name='new']"));
//		
//		clickElement(switchToNewOpt,"New Opportunity Button");
//	
//		WebElement Opname = driver.findElement(By.xpath("//input[@name='opp3']"));
//		enterText(Opname, "Dev", "Account Name");
//		WebElement OpDate = driver.findElement(By.xpath("//input[@name='opp9']"));	
//		clickElement(OpDate,"Close Date Calender");
//		WebElement OpDateselect= driver.findElement(By.xpath("//table[@id='datePickerCalendar']/tbody/tr[@id='calRow4']/td[text()='25']"));
//		
//		clickElement(OpDateselect,"Close Date Selected");
//		WebElement Opstage = driver.findElement(By.xpath("//select[@name='opp11']"));
//		Select select = new Select(Opstage);
//		select.selectByVisibleText("Prospecting");
//		
//		WebElement clickToSave = driver.findElement(By.xpath("//*[@id='bottomButtonRow']/input[1]"));
//		
//		clickElement(clickToSave,"Save Button");
//		extentObject.logTestpassed("New Opportunities created successfully");
//		
//		 
//	}
//	@Test
//	public void testcase17() throws Exception {
//		
//		WebElement switchToOpportunities = driver.findElement(By.xpath("//*[@id='Opportunity_Tab']"));
//		mylog.info(switchToOpportunities.isDisplayed()+"  Opportunities tab clicked");
//		clickElement(switchToOpportunities,"Opportunities Button");
//		
//		WebElement switchToPipeine = driver.findElement(By.linkText("Opportunity Pipeline"));
//		mylog.info(switchToPipeine.isDisplayed()+"  Opportunities Pipeline clicked");
//	
//		clickElement(switchToPipeine,"Opportunity Pipeline");
//		mylog.info(" Opportunities PipeLine report opened");
//		extentObject.logTestInfo("Opportunities Pipeline report opened");
//		
//		
//		 
//	}
//	
//	@Test
//	public  void testcase18() throws Exception {
//		
//
//		WebElement switchToOpportunities = driver.findElement(By.xpath("//*[@id='Opportunity_Tab']"));
//		mylog.info(switchToOpportunities.isDisplayed());
//		
//		clickElement(switchToOpportunities,"Opportunities Button");
//		
//		WebElement switchToStuckOpt = driver.findElement(By.linkText("Stuck Opportunities"));
//		mylog.info(switchToStuckOpt.isDisplayed());
//		clickElement(switchToStuckOpt," Stuck Opportunities clicked");
//		mylog.info(" Stuck Opportunities report opened");
//		extentObject.logTestInfo("Stuck Opportunities report opened");
// 
//	}
//	@Test
//	public  void testcase19() throws Exception {
//		
//
//		WebElement switchToOpportunities = driver.findElement(By.xpath("//*[@id='Opportunity_Tab']"));
//		mylog.info(switchToOpportunities.isDisplayed());
//		clickElement(switchToOpportunities,"Opportunities Button");
//		
//		WebElement switchToQSInterval = driver.findElement(By.id("quarter_q"));
//		mylog.info(switchToQSInterval .isDisplayed());
//		clickElement(switchToQSInterval,"Quarterly Summary clicked");
//         Select select = new Select(switchToQSInterval);
//		 List<WebElement> contents = select.getOptions();
//		 for(WebElement intervals:contents) {
//			 mylog.info(intervals.getText());
//		 }
//		  select.selectByVisibleText("Current FQ");
//		  
//		  WebElement switchToQSInclude = driver.findElement(By.id("open"));
//			mylog.info(switchToQSInclude.isDisplayed()+"Qclicked");
//			clickElement(switchToQSInclude,"Quarterly Summary include ");
//			
//	         Select select1 = new Select(switchToQSInclude);
//			 List<WebElement> contents2 = select1.getOptions();
//			 for(WebElement includeopt:contents2) {
//				 mylog.info(includeopt.getText());
//			 }
//			  select1.selectByVisibleText("Open Opportunities");
//			  
//			  WebElement switchToRunReport = driver.findElement(By.xpath("//input[@title='Run Report']"));
//			  clickElement(switchToRunReport,"Run Report Button");
//			  mylog.info("Report page is Displayed");
//			  extentObject.logTestInfo("Report page  shows as expected");
//		}
//			
//         
	
}
