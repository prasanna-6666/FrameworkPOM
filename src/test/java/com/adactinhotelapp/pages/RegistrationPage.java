package com.adactinhotelapp.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.adactinhotelapp.utils.ElementUtils;

public class RegistrationPage extends BasePage{
	
	private WebDriver driver;
	private ElementUtils elementUtils; 
	
	@FindBy(xpath="//a[contains(text(),'New User Register Here')]")
	public WebElement registerLink;
	

@FindBy(xpath="//input[@name=\"username\"]")
private WebElement username;

@FindBy(xpath="//input[@name=\"password\"]")
private WebElement password;

@FindBy(xpath="//input[@name=\"re_password\"]")
private WebElement confirmPassword;

@FindBy(xpath="//input[@name=\"full_name\"]")
private WebElement fullName;

@FindBy(xpath="//input[@name=\"email_add\"]")
private WebElement emailAddress;

@FindBy(xpath="//input[@name=\"captcha\"]")
private WebElement captchaText;

@FindBy(xpath="//input[@name=\"tnc_box\"]")
private WebElement termsCheckbox;

@FindBy(xpath="//input[@name=\"Submit\"]")
private WebElement registerButton;

@FindBy(xpath="//input[@name=\"rest\"]")
private WebElement resetButton;

	
	public RegistrationPage(WebDriver driver) {
		 super(driver);
		 this.driver=driver;
		 elementUtils = new ElementUtils(driver);
	} 
	
	public void registerLink()
	{
		registerLink.click();
	}
	
	public void username(String text)
	{
	    username.sendKeys(text);
	}

	public void password(String text)
	{
	    password.sendKeys(text);
	}

	public void confirmPassword(String text)
	{
	    confirmPassword.sendKeys(text);
	}

	public void fullName(String text)
	{
	    fullName.sendKeys(text);
	}

	public void emailAddress(String text)
	{
	    emailAddress.sendKeys(text);
	}

	public void captchaText(String captcha)
	{
	    captchaText.sendKeys(captcha);
	}

	public void termsCheckbox()
	{
	    termsCheckbox.click();
	}

	public void registerButton()
	{
	    registerButton.click();
	}

	public void resetButton()
	{
	    resetButton.click();
	}

}
