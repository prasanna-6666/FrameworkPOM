package com.adactinhotelapp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.adactinhotelapp.utils.ElementUtils;

public class SearchHotelPage extends BasePage{
	
	private WebDriver driver;
	private ElementUtils elementUtils; 
	
	//By locators
	//private By locationDropdown=By.xpath("//select[@name='location']");
	//using Page Factory
	@FindBy(xpath="//select[@name='location']")
	private WebElement locationDropdown;
	
	@FindBy(xpath="//select[@name='hotels']")
	private WebElement hotelsDropdown;
	
	@FindBy(xpath="//select[@name='room_type']")
	private WebElement roomtypeDropdown;
	
	@FindBy(xpath="//select[@name='room_nos']")
	private WebElement noofroomsDropdown;
	
	@FindBy(xpath="//input[@name='datepick_in']")
	private WebElement checkinDate;
	
	@FindBy(xpath="//input[@name='datepick_out']")
	private WebElement checkoutdate;
	
	@FindBy(xpath="//select[@name='adult_room']")
	private WebElement adultsperroomDropdown;
	
	@FindBy(xpath="//select[@name='child_room']")
	private WebElement childperroomDropdown;
	
	@FindBy(xpath="//input[@name='Submit']")
	private WebElement submitButton;
	
	
	public SearchHotelPage(WebDriver driver) {
		 super(driver);
		 this.driver=driver;
		 elementUtils = new ElementUtils(driver);
	} 
	
	public void locationDropdown(String option)
	{
		//elementUtils.getElement(locationDropdown).sendKeys(option);
		locationDropdown.sendKeys(option);
	}
	
	public void hotelsDropdown(String option)
	{
		hotelsDropdown.sendKeys(option);
	}
	
	public void roomtypeDropdown(String option)
	{
		roomtypeDropdown.sendKeys(option);
	}
	
	public void noofroomsDropdown(String option)
	{
		noofroomsDropdown.sendKeys(option);
	}
	
	public void adultsperroomDropdown(String option)
	{
		adultsperroomDropdown.sendKeys(option);
	}
	
	public void childperroomDropdown(String option)
	{
		childperroomDropdown.sendKeys(option);
	}
	public void checkinDate(String text)
	{
		checkinDate.sendKeys(text);
	}
	
	public void checkoutdate(String text)
	{
		checkoutdate.sendKeys(text);
	}
	
	public void submitButton()
	{
		submitButton.click();
	}
	
	

}
