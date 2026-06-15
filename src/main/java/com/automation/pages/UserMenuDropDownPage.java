package com.automation.pages;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseSalesForce;
import com.automation.base.BaseTest;
import com.automation.pages.base.BasePage;
import com.automation.utility.Constants;
import com.automation.utility.ExtentReportsUtility;

public class UserMenuDropDownPage extends BasePage {

    @FindBy(id="userNavLabel")
    WebElement profileButton;

    @FindBy(xpath="//a[text()='Developer Console']")
    WebElement developerConsole;

    @FindBy(xpath="//a[text()='Logout']")
    WebElement logout;

    @FindBy(xpath="//div[@id='userNav-menuItems']/a")
    List<WebElement> menuItems;

    public UserMenuDropDownPage(WebDriver driver) {
        super(driver);
    }

    public void clickProfile() {
        clickElement(profileButton,"Profile");
    }

    public void clickDeveloperConsole() {
        clickElement(developerConsole,"Developer Console");
    }

    public void clickLogout() {
        clickElement(logout,"Logout");
    }

    public List<String> getMenuItems() {
        List<String> actual = new ArrayList<>();
        for(WebElement ele : menuItems) {
            actual.add(ele.getText().trim());
        }
        return actual;
    }
}





//public class UserMenuDropDownPage extends BasePage {
//	private static Logger mylog =  LogManager.getLogger(UserMenuDropDownPage.class);	
//	protected ExtentReportsUtility extentObject=ExtentReportsUtility.getInstance();
//	
//	
//	@FindBy(xpath="//*[@id='userNavLabel']") WebElement switchToProfile;
//	@FindBy(xpath="//div[@id='userNav-menuItems']/a") WebElement passWordEle;
//	@FindBy(xpath="//a[text()='Logout']") WebElement switchToLogout;	
//	
//	@FindBy(xpath="//a[text()='Developer Console']")WebElement switchToDevConsole;
//	
//	public UserMenuDropDownPage(WebDriver driver)
//	{
//		//PageFactory.initElements(driver, this);
//		super(driver);
//	}
//	
//	public void switchToProfile() {
//		
//		clickElement(switchToProfile,"Profile Button");	
//	}
//	
//	
//public void switchToDevConsole() {
//		
//		clickElement(switchToDevConsole,"Dev Console");	
//	}
//public void switchToLogout() {
//	
//		clickElement(switchToLogout,"Logout Button");	
//	}
	
	
//	public void testcase5() throws Exception
//	{
//			
//			WebElement switchToProfile = driver.findElement(By.xpath("//*[@id='userNavLabel']"));
//			mylog.info(switchToProfile.isDisplayed());
//				clickElement(switchToProfile,"Profile Button");
//				//WebElement elSettings = driver.findElement(By.xpath("//a[text()='My Settings']"));
//				List<String> expected = Arrays.asList("My Profile","My Settings","Developer Console","Switch to Lightning Experience", "Logout");
//				List<WebElement> menu = driver.findElements(By.xpath("//div[@id='userNav-menuItems']/a"));
//				boolean retval=false;
//				try
//				{
//					retval=checkMenuItems(expected,menu);
//					Assert.assertEquals(retval,true,"Menu List is not matching");
//					mylog.info("Settings is available...");
//					extentObject.logTestpassed("Test case Passed");
//					
//					
//				}
//				catch(Throwable ex){
//					ex.printStackTrace();
//					 mylog.info("Test case Failed");
//					 extentObject.logTestFailed("Test case Failed");
//					  String filename=new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
//					  //takeScreenshot(Constants.SCREENSHOT_DIRECTORY_PATH+filename+".png");
//					  Assert.fail("Menu List is not matching");
//				}
//	}
//				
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
//			extentObject.logTestInfo("Rport Field is updated");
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

