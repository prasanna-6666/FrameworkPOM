
package com.adactinhotelapp.tests;

import java.util.HashMap;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.adactinhotelapp.base.BaseTest;
import com.adactinhotelapp.pages.RegistrationPage;
import com.adactinhotelapp.utils.ExcelUtils;

public class ValidateRegistrationPagePOMUsingPageFactory extends BaseTest {

    @Test(dataProvider="getTestData")
    public void validateRegistrationTest(HashMap<String,String> dataMap)
    {
        // Creating object for Registration Page

        RegistrationPage rp = PageFactory.initElements(driver, RegistrationPage.class);

        // Clicking New User Register Here link

        rp.registerLink();

        // Entering registration details

        rp.username(dataMap.get("Username"));

        rp.password(dataMap.get("Password"));

        rp.confirmPassword(dataMap.get("Confirm Password"));

        rp.fullName(dataMap.get("Full Name"));

        rp.emailAddress(dataMap.get("Email Address"));
        try {
			Thread.sleep(14000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        // CAPTCHA requires a dynamic/manual or test-environment solution

        rp.termsCheckbox();

        rp.registerButton();
    }

    @DataProvider
    public Object[][] getTestData()
    {
        Object[][] data = new Object[1][1];

        HashMap<String,String> testDataMap =
                ExcelUtils.getTestDataFromExcel("TC104");

        data[0][0] = testDataMap;

        return data;
    }

}
