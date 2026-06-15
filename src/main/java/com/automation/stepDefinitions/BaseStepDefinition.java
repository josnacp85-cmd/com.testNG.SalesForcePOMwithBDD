package com.automation.stepDefinitions;

import org.openqa.selenium.WebDriver;

import com.automation.utility.DriverManager;

public class BaseStepDefinition {
	protected WebDriver driver() {
        return DriverManager.getDriver();
    }
	
}
