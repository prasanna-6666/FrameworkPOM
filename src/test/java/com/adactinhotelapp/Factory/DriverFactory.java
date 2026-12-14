package com.adactinhotelapp.Factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.adactinhotelapp.exceptions.FrameworkException;
import com.aventstack.chaintest.plugins.ChainTestListener;

public class DriverFactory {
	
	public WebDriver driver;
	//creating properties file object here
	public static Properties configProp;
	
	//intializing driver method here now
	public WebDriver initDriver(Properties configProp)
	{
		//based on browser i need to start browser
		String browserName=configProp.getProperty("browser");
		ChainTestListener.log("Starting browser "+browserName);
		
		switch (browserName.toLowerCase()) {
		case "chrome":
			driver=new ChromeDriver();
			ChainTestListener.log("Chrome browser has been started");
			break;
			
		case "firefox":
			driver=new FirefoxDriver();
			break;
			
		case "edge":
			driver=new EdgeDriver();
			break;
			
		default:
			FrameworkException fe=new FrameworkException("please pass the right browser..choose chrome/firefox/edge");
			throw new FrameworkException("Invalid Browser Exception");
		}
		
		driver.get(configProp.getProperty("url"));
		ChainTestListener.log("App has been launched using url "+configProp.getProperty("url"));
		driver.manage().window().maximize(); 
		
		return driver;
	}
	
	public Properties initProp()
	{
		//here we are reading file for test/resources>>config>>properties file, so using FILE INPUT STREAM and copying path from properties that to from src. checked exception will come, so will user try catch here

		FileInputStream fis=null;
		try {
			fis=new FileInputStream("src\\test\\resources\\config\\qa.config.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//need to create obj for properties class, already up reference is there so we are gonna use it, configProp
		configProp=new Properties();
		//we are gonna load here
		try {
			configProp.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		//instead of syso we will use the log
		ChainTestListener.log("Properties file has been initialized");
		return configProp;
	}
	public File getScreenshotFile() {
		File srcFile=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		return srcFile;
		}

}
