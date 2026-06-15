package com.automation.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import com.automation.base.BaseSalesForce;
import com.automation.base.BaseTest;
import com.automation.pages.base.BasePage;
import com.automation.utility.ExtentReportsUtility;

public class ContactsPage extends BasePage{
	private static Logger mylog =  LogManager.getLogger(ContactsPage.class);
	protected ExtentReportsUtility extentObject=ExtentReportsUtility.getInstance();
	
	public ContactsPage(WebDriver driver)
	{
		super(driver);
	}
//	@Test
//	public void testcase25() throws Exception {
//		
//		WebElement switchToContact = driver.findElement(By.xpath("//*[@id='Contact_Tab']"));
//		mylog.info(switchToContact.isDisplayed());
//		
//	
//		clickElement(switchToContact,"Contact Tab");
//	    mylog.info("Contact Tab is Opened");
//	    extentObject.logTestInfo("Contact Tab Opened" );
//	    
//	    WebElement switchToContactNew = driver.findElement(By.xpath("//input[@name='new']"));
//
//	    clickElement(switchToContactNew,"Contact New View");
//		
//	    WebElement ContactLastname = driver.findElement(By.xpath("//input[@name='name_lastcon2']"));
//		enterText(ContactLastname, "CP", "Last Name");
//		
//		mylog.info(driver.getTitle());
//		WebElement Accountname = driver.findElement(By.xpath("//input[@name='con4']/parent::span/a/img"));
//		
//		 clickElement(Accountname,"Account Name");
//		
//		
//		Thread.sleep(2000);
//		//WebElement ResultFrame = driver.findElement(By.id("resultsFrame"));
//		
//		String mainWindow=driver.getWindowHandle();
//		for(String childWindow :driver.getWindowHandles()) {
//			if(!childWindow.equalsIgnoreCase(mainWindow)) {
//				driver.switchTo().window(childWindow);
//			}
//		}
//		mylog.info(driver.getTitle());
//		    
//		//driver.switchTo().defaultContent();
//		driver.switchTo().frame("resultsFrame");
//		WebElement elemtnAxis = driver.findElement(By.xpath("//table[@class='list']/tbody/tr[@class='dataRow odd']/th/a[contains(text(),'Axis')]"));
//		
//		clickElement(elemtnAxis,"Element axis");
//		
//		driver.switchTo().window(mainWindow);
//
//		driver.switchTo().defaultContent();
//		WebElement clickToSave = driver.findElement(By.xpath("//*[@id='bottomButtonRow']/input[1]"));
//	
//		clickElement(clickToSave,"Save");
//		mylog.info("New Contact is Created");
//		extentObject.logTestpassed("New Contact created");
//				 
//		 }
//	
//	@Test
//	public void testcase26() throws Exception {
//		
//		WebElement switchToContact = driver.findElement(By.xpath("//*[@id='Contact_Tab']"));
//		mylog.info(switchToContact.isDisplayed());
//		
//		clickElement(switchToContact,"Contact Tab");
//	    mylog.info("Contact Tab is Opened");
//	    
//	    WebElement switchToNewView = driver.findElement(By.xpath("//span[@class='fFooter']/a[2]"));
//
//	   
//	    clickElement(switchToNewView,"New Contact View Tab");
//	
//		
//	    WebElement ContactViewname = driver.findElement(By.xpath("//input[@id='fname']"));
//		enterText(ContactViewname, "Style6", "View Name");
//		
//		
//		WebElement ContactViewUnique = driver.findElement(By.xpath("//input[@id='devname']"));
//		
//		
//		 clickElement(ContactViewUnique,"New Contact View Unique Name");
//		
//		
//		WebElement clickToSave = driver.findElement(By.xpath("//div[@class='pbBottomButtons']/table/tbody/tr/td/input[1]"));
//		clickElement(clickToSave,"Save");
//		
//		mylog.info("New Contact View  is Created");
//		extentObject.logTestpassed("New Contact View created");		 
//		 
//				 
//		 }
//	
//	@Test
//	public void testcase27() throws Exception {
//	
//		
//		WebElement switchToContact = driver.findElement(By.xpath("//*[@id='Contact_Tab']"));
//		mylog.info(switchToContact.isDisplayed());
//		clickElement(switchToContact,"Contact Tab");
//	    mylog.info("Contact Tab is Opened");
//	 
//	    WebElement ContactViewname = driver.findElement(By.xpath("//select[@id='hotlist_mode']"));
//	  
//	    clickElement(ContactViewname,"Contact View Name");
//	
//	    Select select = new Select(ContactViewname);
//		select.selectByVisibleText("Recently Created");
//		extentObject.logTestpassed("Contact View displayed as expected");
//
//				 
//		 }
//
//	@Test
//	public void testcase28() throws Exception {
//	
//		WebElement switchToContact = driver.findElement(By.xpath("//*[@id='Contact_Tab']"));
//		mylog.info(switchToContact.isDisplayed());
//		
//		clickElement(switchToContact,"Contact Tab");
//	    mylog.info("Contact Tab is Opened");
//	 
//	    WebElement ContactViewname = driver.findElement(By.xpath("//select[@name='fcf']"));
//	    
//	    //actions.moveToElement(ContactViewname).build().perform();
//	   // ContactViewname.click();
//	    Select select = new Select(ContactViewname);
//		select.selectByVisibleText("My Contacts");
//		
//		
//		WebElement ContactViewnamelist = driver.findElement(By.xpath("//input[@name='go']"));
//		
//		clickElement(ContactViewnamelist,"Contact View Name");
//		
//		mylog.info("Contact View displays with My contact details");
//		extentObject.logTestpassed("Contact View displays with contact details");
//				 
//		 }
//	@Test
//	public void testcase29() throws Exception {
//	
//		WebElement switchToContact = driver.findElement(By.xpath("//*[@id='Contact_Tab']"));
//		mylog.info(switchToContact.isDisplayed());
//	
//		clickElement(switchToContact,"Contact Tab");
//	    mylog.info("Contact Tab is Opened");
//	 
//	    WebElement RecentContactDetails = driver.findElement(By.xpath("//div[@class='hotListElement']//table[@class='list']/tbody/tr[2]/th/a"));
//	    
//	    //actions.moveToElement(ContactViewname).build().perform();
//	 
//	    clickElement(RecentContactDetails,"Recent Contact Details");
//	    
//		mylog.info("Recent Contact Details displayed");
//		extentObject.logTestpassed("Recent contact details displayed");
//				 
//		 }
//	
//	@Test
//	public void testcase30() throws Exception {
//	
//		WebElement switchToContact = driver.findElement(By.xpath("//*[@id='Contact_Tab']"));
//		mylog.info(switchToContact.isDisplayed());
//	    mylog.info("Contact Tab is Opened");
//	    clickElement(switchToContact,"Contact Tab");
//	    
//	    WebElement switchToNewView = driver.findElement(By.xpath("//span[@class='fFooter']/a[2]"));
//	    clickElement(switchToNewView,"Contact New View");
//		
//		WebElement ContactViewUnique = driver.findElement(By.xpath("//input[@id='devname']"));
//		enterText(ContactViewUnique, "New Unique View_1", "New Unique View ");
//		
//		clickElement(ContactViewUnique,"Contact View Unique Name");
//		
//		
//		WebElement clickToSave = driver.findElement(By.xpath("//div[@class='pbBottomButtons']/table/tbody/tr/td/input[1]"));
//		
//		clickElement(clickToSave,"Save");
//		
//		//WebElement ContactViewnameLabel = driver.findElement(By.xpath("//*[@id='editPage']/div[2]/div[1]/div[2]/table/tbody/tr[1]/td[1]/label/text()"));
//		WebElement ContactViewnameError = driver.findElement(By.xpath("//input[@id='fname']/following-sibling::div[@class='errorMsg']"));
//		mylog.info(ContactViewnameError.getText()+" in View Name field");
//		extentObject.logTestpassed("New Contact created");
//				 
//
//				 
//		 }
//	
//	@Test
//	public void testcase31() throws Exception {
//	
//		WebElement switchToContact = driver.findElement(By.xpath("//*[@id='Contact_Tab']"));
//		mylog.info(switchToContact.isDisplayed());	
//	    clickElement(switchToContact,"Contact Tab");
//	    mylog.info("Contact Tab is Opened");	    
//	    WebElement switchToNewView = driver.findElement(By.xpath("//span[@class='fFooter']/a[2]"));
//	    clickElement(switchToNewView,"New View");
//	    WebElement ContactViewname = driver.findElement(By.xpath("//input[@id='fname']"));
//		enterText(ContactViewname, "ABCD", "View Name");
//
//		WebElement ContactViewUnique = driver.findElement(By.xpath("//input[@id='devname']"));
//		enterText(ContactViewUnique, "EFGH", "View Unique Name");
//		WebElement clickToCancel = driver.findElement(By.xpath("//div[@class='pbBottomButtons']/table/tbody/tr/td/input[2]"));
//		clickElement(clickToCancel,"Cancel button");
//		mylog.info("New View should not be created");
//		extentObject.logTestpassed("Error messge is displayed for the discrepency");
//		 }
//	@Test
//	public void testcase32() throws Exception {
//	
//		WebElement switchToContact = driver.findElement(By.xpath("//*[@id='Contact_Tab']"));
//		mylog.info(switchToContact.isDisplayed());
//		clickElement(switchToContact,"Contact Tab");
//	    mylog.info("Contact Tab is Opened");    
//	    WebElement switchToContactNew = driver.findElement(By.xpath("//input[@name='new']"));
//	    clickElement(switchToContactNew,"New View");
//	    WebElement ContactLastname = driver.findElement(By.xpath("//input[@name='name_lastcon2']"));
//		enterText(ContactLastname, "Sam", "Last Name");
//		mylog.info(driver.getTitle());
//		WebElement Accountname = driver.findElement(By.xpath("//input[@name='con4']/parent::span/a/img"));
//		clickElement(Accountname,"Account Name");
//		Thread.sleep(2000);
//		//WebElement ResultFrame = driver.findElement(By.id("resultsFrame"));
//		
//		String mainWindow=driver.getWindowHandle();
//		for(String childWindow :driver.getWindowHandles()) {
//			if(!childWindow.equalsIgnoreCase(mainWindow)) {
//				driver.switchTo().window(childWindow);
//			}
//		}
//		mylog.info(driver.getTitle());
//		    
//		//driver.switchTo().defaultContent();
//		driver.switchTo().frame("resultsFrame");
//		WebElement AddedAccounts = driver.findElement(By.xpath("//table[@class='list']/tbody/tr[@class='dataRow odd']/th/a[contains(text(),'Axis')]"));
//		
//		clickElement(AddedAccounts,"Added Accounts");
//		driver.switchTo().window(mainWindow);
//
//		driver.switchTo().defaultContent();
//		WebElement clickToSave = driver.findElement(By.xpath("//*[@id='bottomButtonRow']/input[2]"));
//		clickElement(clickToSave,"Save");
//		
//		mylog.info("New Contact is Created");
//		extentObject.logTestpassed("New Contact is created");
//				 
//		 
//				 
//		 }
}
