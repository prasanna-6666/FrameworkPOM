package com.adactinhotelapp.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ValidateLoginUsingDataProvider {
	
	WebDriver driver;
	@BeforeMethod
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	}
	
	@Test(dataProvider ="getTestData")
	public void validateLoginTest1(String username,String password,String expTitle)
	{
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@name='login']")).click();
		Assert.assertEquals(driver.getTitle(),expTitle);
		
	}
	
	@DataProvider
	public Object[][] getTestData()
	{
		String[][] data=new String[4][3];
		data[0][0]="Prasannaaa";
		data[0][1]="649K07";
		data[0][2]="Adactin.com - Search Hotel";
		
		data[1][0]="Prasannaaa";
		data[1][1]="649K0";
		data[1][2]="Adactin.com - Hotel Reservation System";
		
		data[2][0]="Prasanna";
		data[2][1]="649K07";
		data[2][2]="Adactin.com - Hotel Reservation System";
		
		data[3][0]="Prasaaaa";
		data[3][1]="640";
		data[3][2]="Adactin.com - Hotel Reservation System";
		
		return data;
	}
	
	@AfterMethod
	public void teardown()
	{
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.quit();
	}


	
}
