package com.adactinhotelapp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.adactinhotelapp.utils.ElementUtils;
import com.aventstack.chaintest.plugins.ChainTestListener;

public class LoginPage  extends BasePage{
	
	private WebDriver driver;
	private ElementUtils elementUtils;

	//elements or locators ==>WebElement(with Page factory) or By(without Page Factory)
	
	//Standard POM Implementation
	
	//By locators
	/*private final By usernameTextbox=By.xpath("//input[@name='username']");
	private final By passwordTextbox=By.xpath("//input[@name='password']");
	private final By loginButton=By.xpath("//input[@name='login']");*/
	
	//POM implementation using Page Factory
	 
	@FindBy(xpath="//input[@name='username']")
	private WebElement usernameTextbox;
	
	@FindBy(xpath="//input[@name='password']")
	private WebElement passwordTextbox;
	
	@FindBy(xpath="//input[@name='login']")
	private WebElement loginButton;
	
	
	public LoginPage(WebDriver driver) {
	    super(driver);
	    this.driver=driver;
	    elementUtils = new ElementUtils(driver);
	}
	
	//methods
	
	public void usernameTextbox(String text)
	{
		//elementUtils.getElement(usernameTextbox).sendKeys(text);
		usernameTextbox.sendKeys(text);
		ChainTestListener.log("Entering text "+text+"into textbox usernameTextbox");
	}
	
	public void passwordTextbox(String text)
	{
		//elementUtils.getElement(passwordTextbox).sendKeys(text);
		passwordTextbox.sendKeys(text);
		ChainTestListener.log("Entering text "+text+"into textbox passwordTextbox");
	}
	
	public void loginButton()
	{
		//elementUtils.getElement(loginButton).click();
		loginButton.click();
		ChainTestListener.log("Clicked Login Button");
	}
	
	public void doLogin()
	{
		usernameTextbox(prop.getProperty("username"));
		passwordTextbox(prop.getProperty("password"));
		loginButton();
	}
	
	
}
