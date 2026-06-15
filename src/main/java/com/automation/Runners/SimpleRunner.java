package com.automation.Runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"src/main/resources/features"},
		glue= {"com.automation.stepDefinitions"},
		dryRun=true,
		tags="@smoke",
		plugin= {"pretty",
				"json:target/cucumber-reports/cucumber.json",
				"html:target/cucumber-reports/cucumberreport.html"
				
		}
		
		)
public class SimpleRunner extends AbstractTestNGCucumberTests{

}
