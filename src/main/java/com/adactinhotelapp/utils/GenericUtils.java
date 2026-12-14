package com.adactinhotelapp.utils;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class GenericUtils {

    public static File getScreenshotFile(WebDriver driver) {

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        return srcFile;
    }
}