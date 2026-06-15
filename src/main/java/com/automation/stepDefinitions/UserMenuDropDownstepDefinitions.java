package com.automation.stepDefinitions;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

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
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.UserMenuDropDownPage;
import com.automation.pages.LoginPage;
import com.automation.test.UserMenuDropDownTest;
import com.automation.utility.Constants;
import com.automation.utility.DriverManager;
import com.automation.utility.ExtentReportsUtility;
import com.salesforce.oauth.SalesforceAuth;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class UserMenuDropDownstepDefinitions extends BaseStepDefinition{
	UserMenuDropDownPage dropdown;
	WebDriver driver;
	public static WebDriverWait wait;
	private static Logger mylog =  LogManager.getLogger(UserMenuDropDownstepDefinitions.class);	
	//@FindBy(xpath="//*[@id='userNavButton']") WebElement switchToProfile;
	
	
	@Given("User is logged into the application")
	public void user_is_logged_into_the_application() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		dropdown=new UserMenuDropDownPage(driver());
		dropdown.LaunchSalesForceAuth("chrome");
		DriverManager.setDriver(dropdown.getDriver());
		//LaunchSalesForceAuth("chrome");
		Thread.sleep(3000);
	    //throw new io.cucumber.java.PendingException();
	}

	@When("User clicks on the user menu dropdown")
	public void user_clicks_on_the_user_menu_dropdown() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		//switchToProfile.click();
		dropdown.clickProfile();
		//clickElement(switchToProfile,"MyProfle Link");

	}

	@Then("User menu should display the following options:")
	public void user_menu_should_display_the_following_options(io.cucumber.datatable.DataTable dataTable) {
	    // Write code here that turns the phrase above into concrete actions
	    // For automatic transformation, change DataTable to one of
	    // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
	    // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
	    // Double, Byte, Short, Long, BigInteger or BigDecimal.
	    //
	    // For other transformations you can register a DataTableType.
	    throw new io.cucumber.java.PendingException();
	}

	
	@Then("i should be able to see homepage")
	public void i_should_be_able_to_see_homepage() throws Exception {
		//dropdown=new UserMenuDropDownPage(driver);
	}
	
	@Then("User Menu should display the following options")
	public void user_menu_should_display_the_following_options1(DataTable dataTable) {
		driver=DriverManager.getDriver();
	    List<String> expectedOptions = dataTable.asList();

	    List<WebElement> menuElements = driver.findElements(
	            By.xpath("//div[@id='userNav-menuItems']/a"));

	    List<String> actualOptions = menuElements.stream()
	            .map(WebElement::getText)
	            .collect(Collectors.toList());

	    Assert.assertEquals(actualOptions, expectedOptions,
	            "User menu options are not matching");
	}
}
/*
	
	@Test
	public void testcase5() throws Exception
	{
		UserMenuDropDownPage UserMenu=new UserMenuDropDownPage(driver);
		
		//UserMenu.switchToProfile();
	
//			WebElement switchToEle = driver.findElement(By.xpath("//*[@id='userNavLabel']"));
//       	mylog.info(switchToProfile.isDisplayed());
//				clickElement(switchToEle,"Profile Button");
//				//WebElement elSettings = driver.findElement(By.xpath("//a[text()='My Settings']"));
			List<String> expected = Arrays.asList("My Profile","My Settings","Developer Console","Switch to Lightning Experience", "Logout");
			List<WebElement> elements = driver.findElements(By.xpath("//div[@id='userNav-menuItems']/a"));
			boolean retval=false;
		try
		{
	        List<String> elementsTexts = new ArrayList<String>();
		
//			for (WebElement el : elements) {
//				elementsTexts.add(el.getText().trim());
//				retval=elementsTexts.equals(expected);
//			Assert.assertEquals(retval,true,"Menu List is not matching");

			retval=checkMenuItems(expected,elements);
			Assert.assertEquals(retval,true,"Menu List is not matching");
			mylog.info("Settings is available...");
			extentObject.logTestpassed("Test case Passed");
					//mylog.info(el.getText());
					//extentObject.logTestInfo(el.getText());
				//}
				
			
		
			mylog.info("Settings is available...");
			extentObject.logTestpassed("Test case 5 Passed");
			
			
		}
		catch(Throwable ex){
		ex.printStackTrace();
		 mylog.info("Test case Failed");
		 extentObject.logTestFailed("Test case Failed");
		  String filename=new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
		  takeScreenshot(Constants.SCREENSHOT_DIRECTORY_PATH+filename+".png");
		  Assert.fail("Menu List is not matching");
}
}
				
//	@Test
//	public void testcase6() throws Exception {
//	    WebElement switchToUser = driver.findElement(By.xpath("//*[@id='userNavLabel']"));
//	    mylog.info(switchToUser.isDisplayed());
//	    
//			clickElement(switchToUser,"Profile Button");
//			
//	     WebElement switchToMyProfile= driver.findElement(By.xpath("//a[text()='My Profile']"));
//		
//	       clickElement(switchToMyProfile,"My Profile Option");
//		
//			WebElement switchToEditContact= driver.findElement(By.xpath("//*[contains(@class,'contactInfoLaunch editLink')]"));
//
//			clickElement(switchToEditContact,"Edit Contact");
//			//Thread.sleep(2000);
//			driver.switchTo().frame("contactInfoContentId");
//			WebElement switchToAbout= driver.findElement(By.xpath("//*[@id='aboutTab']/a"));
//
//			clickElement(switchToAbout,"About Option");
//			
//			WebElement lastname = driver.findElement(By.id("lastName"));
//		   enterText(lastname,"CP", "last name");
//		  //Code for save All
//		   WebElement clicktoSave= driver.findElement(By.xpath("//input[@type='button' and @value='Save All']"));
//		 
//		 clickElement(clicktoSave,"Save Button");
//		   //Code for cancel
////		WebElement clicltoCancel = driver.findElement(By.xpath("//input[@type='button' and @value='Cancel']"));
////		Actions actions7=new Actions(driver);
////		actions7.moveToElement(clicltoCancel).build().perform();
////		 clicltoCancel.click();
//		   Thread.sleep(1000);
//		
//		   driver.switchTo().defaultContent();
//		   
//		   
//		   WebElement Switchtopost= driver.findElement(By.xpath("//a[@id='publisherAttachTextPost']"));
//		 
//		   clickElement(Switchtopost,"Post Button");
//		 
//		   //presentation
//		   Thread.sleep(2000);
//		 WebElement enterpost= driver.findElement(By.xpath("//div[@id='richTextEditorContainer']/div/div/div/iframe"));
//		   
//		 driver.switchTo().frame(enterpost);
//		 
//		 WebElement editor = driver.findElement(By.xpath("//body[@role='textbox' and @contenteditable='true']"));
//		 editor.sendKeys("Post this comment at the text area - Added Josna");
//
//		 driver.switchTo().defaultContent();
//		    WebElement switchToShare= driver.findElement(By.xpath("//input[@id='publishersharebutton']"));
//		  
//			clickElement(switchToShare,"Share Button");
//			
//			Thread.sleep(2000);
//			WebElement switchToAddFile= driver.findElement(By.xpath("//a[@id='publisherAttachContentPost']"));
//		
//			clickElement(switchToAddFile,"Add File Button");
//			
//			WebElement AddFileFrmComputer= driver.findElement(By.xpath("//a[@id='chatterUploadFileAction']"));
//		
//			clickElement(AddFileFrmComputer,"Add File from Computer ");
//		
//			WebElement ChooseFileFrmComputer= driver.findElement(By.xpath("//input[@id='chatterFile']"));
//			
//		    ChooseFileFrmComputer.sendKeys("/Users/josnajayaram/Desktop/Java_TekArch/Textcase6 document.txt");
//		    
//			
//		    clickElement(switchToShare,"Share Button");
//			Thread.sleep(3000);
//			Actions actions=new Actions(driver);
//		    WebElement UploadPic= driver.findElement(By.xpath("//div[@class='leftContent']/div[@id='photoSection']/div[@class='photoUploadSection']/a[@id='uploadLink']"));
//		    actions.moveToElement(UploadPic).click().perform();
//		    
//		    
//		    WebElement uploadPicFrame= driver.findElement(By.xpath("//iframe[@id='uploadPhotoContentId']"));
//			   
//			 driver.switchTo().frame(uploadPicFrame);
//			 
//			 WebElement ChoosephotoFrmComputer= driver.findElement(By.xpath("//div[@class='inProgressOverlay']/parent::body/span/form/input[@type='file']"));
//		    ChoosephotoFrmComputer.sendKeys("/Users/josnajayaram/Desktop/Java_TekArch/Testcase6 image.jpeg");
//		    
//		    WebElement SaveButton= driver.findElement(By.xpath("//div[@class='uploadButtonPanel']/input[2]"));
//		    actions.moveToElement(SaveButton).click().perform();
//		    
//		    Thread.sleep(1000);
//		    WebElement SaveButtoncrop= driver.findElement(By.xpath("//div[@class='uploadButtonPanel']/input[1]"));
//		    actions.moveToElement(SaveButtoncrop).click().perform();
//		    driver.switchTo().defaultContent();
//		    mylog.info("Profile Page Updated...");
//		    extentObject.logTestInfo("Profile Page updated");
//		  
//	}
//	
//	@Test
//	public void testcase7() throws Exception {
//		
//			  WebElement switchToUser = driver.findElement(By.xpath("//*[@id='userNavLabel']"));
//			  mylog.info(switchToUser.isDisplayed());
//				clickElement(switchToUser,"Profile Button");
//	       WebElement switchToSettings= driver.findElement(By.xpath("//a[contains(text(),'My Settings')]"));
//	     
//	   	   clickElement(switchToSettings,"Settings");
//	     
//	       WebElement switchToPersonal= driver.findElement(By.xpath("//span[@id='PersonalInfo_font']"));
//	      
//	   	   clickElement(switchToPersonal,"My Profile");
//	       
//	       WebElement switchToLoginHistory= driver.findElement(By.xpath("//span[@id='LoginHistory_font']"));
//	    
//	   	   clickElement(switchToLoginHistory,"Login History");
//	       WebElement switchToLogLink= driver.findElement(By.xpath("//div[@class='pShowMore']/a"));
//	       
//	   	   clickElement(switchToLogLink,"Log Link Button");
//	      mylog.info("Login history is displayed and the data is downloaded in .csv format.");
//	      extentObject.logTestInfo("Login history is displayed and the data is downloaded in .csv format.");
//	       
//	      
//	       WebElement switchToDisplayLayout= driver.findElement(By.xpath("//span[@id='DisplayAndLayout_font']"));
//	       
//	   	   clickElement(switchToDisplayLayout,"Display Layout");
//	       
//	       WebElement switchToCustTab= driver.findElement(By.xpath("//div[@class='setupLeaf']//a[@id='CustomizeTabs_font']"));
//	   
//	   	   clickElement(switchToCustTab," Custom Tab");
//	       
//	       WebElement switchToCustApp= driver.findElement(By.xpath("//select[@id='p4']"));
//	   
//	   	   clickElement(switchToCustApp,"Custom App");
//	       Select select = new Select(switchToCustApp);
//			select.selectByVisibleText("Salesforce Chatter");
//			
//			WebElement AvailableTabs = driver.findElement(By.xpath("//table[@class='layout']//option[@value='report']"));
//			
//			clickElement(AvailableTabs,"Available Tabs");
//			WebElement FieldToDisplayRightAdd = driver.findElement(By.xpath("//table[@class='layout']//a[@id='duel_select_0_right']"));
//			
//			clickElement(FieldToDisplayRightAdd," Field To Display Right Add button");
//			
//			WebElement clickToSave = driver.findElement(By.xpath("//div[@class='pbBottomButtons']//td[@class='pbButtonb']/input[@title='Save']"));
//			
//			clickElement(clickToSave,"Save Button");
//			mylog.info("Reports field is added to Selected Tabs list ");
//			extentObject.logTestInfo("Report Field is updated");
//			
//			//Email
//			 WebElement switchToEmail= driver.findElement(By.xpath("//span[@id='EmailSetup_font']"));
//		  
//		 	clickElement(switchToEmail," switch To Email");
//			 WebElement MyEmailSettings= driver.findElement(By.xpath("//span[@id='EmailSettings_font']"));
//		
//		   	clickElement(MyEmailSettings,"My Email Settings");
//		       
//		   	WebElement EmailName = driver.findElement(By.xpath("//input[@id='sender_name']"));
//			enterText(EmailName, "Josna CP", "Email Name");
//			
//			WebElement EmailAddress = driver.findElement(By.xpath("//input[@id='sender_email']"));
//			enterText(EmailAddress, "josnacp85@gmail.com", "EmailAddress field");
//			
//			WebElement AutoBcc = driver.findElement(By.xpath("//input[@id='auto_bcc1']"));
//			
//				clickElement(AutoBcc,"Auto BCC");
//			 
//			 WebElement clickToSaveEmail = driver.findElement(By.xpath("//div[@class='pbBottomButtons']//td[@class='pbButtonb']/input[@title='Save']"));
//			
//				clickElement(clickToSaveEmail,"Save Email");
//			 mylog.info("Email Page is update with user email details");
//			 extentObject.logTestInfo("Email Page is update with user email details");
//			 //Calendar
//			
//			 
//			 WebElement switchToCalender= driver.findElement(By.xpath("//span[@id='CalendarAndReminders_font']"));
//		  
//		 	clickElement(switchToCalender,"Calender ");
//			 WebElement ActivityRem= driver.findElement(By.xpath("//span[@id='Reminders_font']"));
//			
//				clickElement(ActivityRem,"Activity Reminder");
//			 
//			 WebElement TestRem= driver.findElement(By.xpath("//input[@id='testbtn']"));
//		
//				clickElement(TestRem,"Test Reminder ");
//			 mylog.info("Sample Reminder pop window is dispayed.");
//			 
//			 
//			 
//	}
//	
	@Test
	public void testcase8() throws Exception {
		
		UserMenuDropDownPage UserMenu=new UserMenuDropDownPage(driver);
        UserMenu.switchToProfile();   
//		WebElement switchToUser = driver.findElement(By.xpath("//*[@id='userNavLabel']"));
//mylog.info(switchToProfile.isDisplayed());
//			clickElement(switchToUser,"Profile Button");
       UserMenu.switchToDevConsole();
//			WebElement switchToDevConsole= driver.findElement(By.xpath("//a[text()='Developer Console']"));
//			clickElement(switchToDevConsole,"Deve Console");
			String salesforceHome=driver.getWindowHandle();
			mylog.info(salesforceHome);
			for(String switchToDevConsole:driver.getWindowHandles())
			{
				mylog.info("devconsole:"+switchToDevConsole);
			mylog.info("salesforcehome:"+salesforceHome);
			if(!switchToDevConsole.equals(salesforceHome)) {
			        driver.switchTo().window(switchToDevConsole);
			        
				     }		
			   }
	}
	
	@Test
	public void testcase9() throws Exception {
    UserMenuDropDownPage UserMenu=new UserMenuDropDownPage(driver);
		
		UserMenu.switchToProfile();
//		  WebElement switchToUser = driver.findElement(By.xpath("//*[@id='userNavLabel']"));
//		  mylog.info(switchToUser.isDisplayed());
//			clickElement(switchToUser,"Profile Button");
	 Thread.sleep(5000);
	 UserMenu.switchToLogout();
//	 WebElement switchToLogout = driver.findElement(By.xpath("//a[text()='Logout']"));
//		clickElement(switchToLogout,"Logout Button");
		mylog.info("User Log Out successfully");
		}
	
	
	*/
//}




  

