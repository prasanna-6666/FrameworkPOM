package com.adactinhotelapp.tests;

import java.util.HashMap;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.adactinhotelapp.base.BaseTest;
import com.adactinhotelapp.constants.AppConstants;
import com.adactinhotelapp.pages.LoginPage;
import com.adactinhotelapp.pages.SearchHotelPage;
import com.adactinhotelapp.utils.ExcelUtils;

//creating a script means, first a fall we'll give locators, by using locators we are retrieving the elements.
//To perform actions on that elements we will write methods.

public class ValidateSearchHotelPagePOMUsingPageFactory extends BaseTest{
	
	@Test(dataProvider="getTestData")
	public void validateSearchHotelTest(HashMap<String,String> dataMap)
	{
		//creating object for login page
		LoginPage lp=new LoginPage(driver);
		//using page factory init() method
		//LoginPage lp=PageFactory.initElements(driver, LoginPage.class);
		lp.doLogin();
		Assert.assertEquals(lp.getTitle(), AppConstants.SEARCH_HOTEL_PAGE_TITLE);
		
		//creating object for Search hotel page
		//SearchHotelPage shp=new SearchHotelPage(driver);
		//using Page Factory init() method
		SearchHotelPage shp=PageFactory.initElements(driver, SearchHotelPage.class);
		shp.locationDropdown(dataMap.get("Location"));
		shp.hotelsDropdown(dataMap.get("Hotels"));
		shp.roomtypeDropdown(dataMap.get("Room Type"));
		shp.noofroomsDropdown(dataMap.get("Number of Rooms"));
		shp.checkinDate(dataMap.get("Check In Date"));
		shp.checkoutdate(dataMap.get("Check Out Date"));
		shp.adultsperroomDropdown(dataMap.get("Adults per Room"));
		shp.childperroomDropdown(dataMap.get("Children per Room"));
		shp.submitButton();
	}
	
	
	@DataProvider
	public Object[][] getTestData()
	{
	    Object[][] data = new Object[1][1];

	    HashMap<String,String> testDataMap =
	        ExcelUtils.getTestDataFromExcel("TC103");

	    data[0][0] = testDataMap;

	    return data;
	}

}
