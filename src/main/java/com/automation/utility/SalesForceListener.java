 package com.automation.utility;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.automation.base.BaseTest;


public class SalesForceListener implements ITestListener{
	
	private static Logger mylog = LogManager.getLogger(SalesForceListener.class);
	ExtentReportsUtility extentObject=ExtentReportsUtility.getInstance();
	
	@Override
	public void onTestStart(ITestResult result) {
		mylog.info(result.getMethod().getMethodName()+"@Test started.............");
		extentObject.startSingleTestReport(result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		mylog.info(result.getMethod().getMethodName()+"@Test ended with Success........");
		extentObject.logTestpassed(result.getMethod().getMethodName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		mylog.error(result.getMethod().getMethodName()+"@Test ended with failure.....");
		extentObject.logTestFailed(result.getMethod().getMethodName());
//		String filename=new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
//		String path=(Constants.SCREENSHOT_DIRECTORY_PATH+filename+".png");
//		takeScreenshot(path);
//		extentObject.logTestWithscreenshot(path);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		mylog.warn(result.getMethod().getMethodName()+"@Test ended with Skip......");
		extentObject.logTestFailed(result.getMethod().getMethodName());
	}

	@Override
	public void onStart(ITestContext context) {
		mylog.info(context.getName()+"My Test started............");
		extentObject.startExtentReport();	
	}

	@Override
	public void onFinish(ITestContext context) {
		mylog.info(context.getName()+"My Test Finished............");
		extentObject.endReport();
	}

}
