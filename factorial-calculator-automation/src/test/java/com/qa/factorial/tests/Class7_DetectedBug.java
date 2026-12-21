package com.qa.factorial.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.factorial.pages.FactorialPage;
import com.qa.factorial.testdata.DataProviderTestdata;

public class Class7_DetectedBug extends BaseTest {
	@Test(testName = "Verify result for negative value",dataProvider = "Detected bug",dataProviderClass = DataProviderTestdata.class)
	public void verifydetectedbug(String input, String expected) {
		FactorialPage fp = pageManager.getFactorialPage();
		fp.enterNumber(input);
		fp.clickCalculate();
		String actual = fp.getResultMessage();
		Assert.assertFalse(fp.isResultDisplayed(), "Result message  not displayed for negative numbers input : " + input);
		System.out.println("Invalid input: " + input + " Actual ouput: " + actual + " Expected output: " + expected);
		Assert.assertTrue(driver.getTitle() != null, "Application should not crash after invalid input:" + input);

	}
}

