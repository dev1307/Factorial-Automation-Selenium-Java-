package com.qa.factorial.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class ScreenshotUtil {
	public static String takeScreenshot(WebDriver driver, String testName) {
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String filePath = "D:\\Devesh\\Full stack Automation testing Growskill It\\factorial-calculator-automation\\target\\screenshot " + testName + "_" + timestamp + ".png";
		try {
			File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			File destination = new File(filePath);
			Files.copy(source, destination);
			System.out.println("Screenshot saved: " + destination.getAbsolutePath());
			return filePath;
		} catch (IOException e) {
			System.out.println("Screenshot could not be saved: " + e.getMessage());
			return null;
		}
	}
}
