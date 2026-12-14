package com.adactinhotelapp.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ValidateLogin {
	
	WebDriver driver;
	@BeforeMethod
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	}
	
	@Test(description="To validate login using valid credentials")
	public void validateLoginTest1()
	{
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Prasannaaa");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("649K07");
		driver.findElement(By.xpath("//input[@name='login']")).click();
		Assert.assertEquals(driver.getTitle(),"Adactin.com - Search Hotel");
		
	}
	
	@Test(description="To validate login using valid username and invalid password")
	public void validateLoginTest2()
	{
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Prasannaaa");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("649K0");
		driver.findElement(By.xpath("//input[@name='login']")).click();
		Assert.assertEquals(driver.getTitle(),"Adactin.com - Hotel Reservation System");
		
	}
	
	@Test(description="To validate login using invalid username and valid password")
	public void validateLoginTest3()
	{
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Prasannaa");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("649K07");
		driver.findElement(By.xpath("//input[@name='login']")).click();
		Assert.assertEquals(driver.getTitle(),"Adactin.com - Hotel Reservation System");
		
	}
	
	@Test(description="To validate login using invalid username and invalid password")
	public void validateLoginTest4()
	{
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Prasannaaaa");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("649K077");
		driver.findElement(By.xpath("//input[@name='login']")).click();
		Assert.assertEquals(driver.getTitle(),"Adactin.com - Hotel Reservation System");
		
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
