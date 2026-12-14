package com.adactinhotelapp.pages;

import org.openqa.selenium.WebDriver;

public class BaseClass {
	protected WebDriver driver;
	public BaseClass(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public String getTitle()
	{
		return driver.getTitle();
	}

}
