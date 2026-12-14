package com.adactinhotelapp.listeners;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.adactinhotelapp.base.BaseTest;
import com.google.common.io.Files;

import io.qameta.allure.Allure;

public class TestNGListener extends BaseTest implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		Allure.label("Test case has been started", result.getMethod().getMethodName());
		
		System.out.println("Test case started");
		
		Allure.step("Starting of test case "+result.getMethod().getMethodName());
		System.out.println(driver.getTitle());
		
		
		}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		
		Allure.step("Test case Completed Successfully "+result.getMethod().getMethodName());
		File srcFile=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		
		//File destFile=new File("C:\\Users\\jmani\\OneDrive\\Desktop\\Testing FLM\\adactin1.png");
		
		String pattern = "yyyy-MM-dd HH:mm:ss";
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);

		String date = simpleDateFormat.format(new Date());
		System.out.println(date);
		
		date=date.replace(":", "-");
		System.out.println(date);

		File destFile=new File(System.getProperty("user.dir")+"\\screenshots\\"+date+".png");
		try {
			Files.copy(srcFile, destFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		Allure.step("Test case Failed "+result.getMethod().getMethodName());
		
		//take screenshot code
		//TakesScreenshot ts=(TakesScreenshot) driver;
		File srcFile=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				
		//File destFile=new File("C:\\Users\\jmani\\OneDrive\\Desktop\\Testing FLM\\adactin1.png");
		
		String pattern = "yyyy-MM-dd HH:mm:ss";
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);

		String date = simpleDateFormat.format(new Date());
		System.out.println(date);
		
		date=date.replace(":", "-");
		System.out.println(date);

		File destFile=new File(System.getProperty("user.dir")+"\\screenshots\\"+date+".png");
		try {
			Files.copy(srcFile, destFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		//System.out.println(driver.getTitle());
		//ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}

	
}
