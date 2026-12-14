package com.adactinhotelapp.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

import com.adactinhotelapp.Factory.DriverFactory;
import com.aventstack.chaintest.plugins.ChainTestListener;
//driver starting and driver killing is mentioned now in BeforeTest, and AfterTest

@Listeners(ChainTestListener.class)
public class BaseTest {
	
	public static WebDriver driver;
	DriverFactory diverFactory;
	Properties prop;
	
	@BeforeTest
	public void setUp()
	{
		//from driver factory need to call webdriver, as it is non static method need to create object
		//diverFactory=new DriverFactory();
		//prop=diverFactory.initProp();
		
		//so present we are initializing properties file in the BeforeTest Annotation
		
		new DriverFactory().initProp();
	}
	
	@BeforeMethod
	public void appLauch()
	{
		//intializing driver here
		diverFactory=new DriverFactory(); 
		driver=diverFactory.initDriver(DriverFactory.configProp); 
	}
	
	@AfterMethod
	public void closeBrowser(ITestResult result)
	{
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//if i need screenshots for fail only then
		if(!result.isSuccess())
		{
		//need to take screenshot ITestResult result
		ChainTestListener.embed(diverFactory.getScreenshotFile(), "image/png");
		}
		
		driver.quit();
		ChainTestListener.log("Browser Closed");
	}
	
	@AfterTest
	public void teardown()
	{
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//driver.quit();
	}
	
	

}
