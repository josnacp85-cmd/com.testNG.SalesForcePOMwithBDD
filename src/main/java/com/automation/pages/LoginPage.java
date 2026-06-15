package com.automation.pages;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.*;
import org.testng.annotations.Optional;
import com.automation.pages.base.BasePage;
import com.automation.utility.Constants;
import com.automation.utility.PropertiesUtility;
import com.salesforce.oauth.SalesforceAuth;

public class LoginPage extends BasePage{
	private static Logger mylog = LogManager.getLogger(BasePage.class);	
	String UserNameData=PropertiesUtility.readDataFromPropertiesFile(Constants.APPLICATION_PROPERTIES,"userName");
	String PasswordData=PropertiesUtility.readDataFromPropertiesFile(Constants.APPLICATION_PROPERTIES,"passWord");
	
	@FindBy(id="username") WebElement userNameEle;
	@FindBy(id="password") WebElement passWordEle;
	@FindBy(id="Login") WebElement submitButton;
	
	public LoginPage(WebDriver driver)
	{
		//PageFactory.initElements(driver, this);
		super(driver);
	}
	
	public void enterUserName(String data) {
		//userNameEle.sendKeys(data);
		enterText(userNameEle, UserNameData, "User Name");
	}
	
	public void enterPassword(String data) {
		//passWordEle.sendKeys(data);
		enterText(passWordEle,PasswordData, "User Password");
	}
	
	public void clickSubmit() {
		submitButton.click();
	}

	
}
