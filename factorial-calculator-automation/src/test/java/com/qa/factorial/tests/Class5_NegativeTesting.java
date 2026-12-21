package com.qa.factorial.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.factorial.pages.FactorialPage;
import com.qa.factorial.testdata.DataProviderTestdata;

public class Class5_NegativeTesting extends BaseTest {
	
	

	@Test(testName = "Verify result for negative value", dataProvider = "negativeInputData", dataProviderClass = DataProviderTestdata.class)
	private void verifyInvalidInput(String input, String expected) {
		FactorialPage fp = pageManager.getFactorialPage();
		fp.enterNumber(input);
		fp.clickCalculate();
		String actual = fp.getResultMessage();
		Assert.assertTrue(fp.isResultDisplayed(), "Result message was not displayed for input: " + input);
		Assert.assertTrue(actual.equalsIgnoreCase(expected),
				"Invalid input: " + input + " Actual ouput: " + actual + " Expected output: " + expected);
		System.out.println("Result : Invalid input: " + input + " Actual ouput: " + actual + " Expected output: " + expected);
		Assert.assertTrue(driver.getTitle() != null, "Application should not crash after invalid input:" + input);

	}

	/*@Test(testName = "Verify result for blank input")
	public void verifyBlankInput() {
	
		FactorialPage fp = pageManager.getFactorialPage();
		fp.clickCalculate();
		Assert.assertTrue(fp.isResultDisplayed(), "No message displayed for Blank input");
		System.out.println("Result message for Blank input is: " + fp.getResultMessage());
		Assert.assertTrue(driver.getTitle() != null, "Application should not crash after Blank input:");*/

	}

	/*
	 * @Test(testName = "Verify result for special character") public void
	 * verifySpecialCharactersInput() { verifyInvalidInput("@#$%"); }
	 * 
	 * @Test(testName = "Verify result for alphabet") public void
	 * verifyAlphabetsInput() { verifyInvalidInput("abc"); }
	 * 
	 * @Test(testName = "Verify result for decimal value") public void
	 * verifyDecimalInput() { verifyInvalidInput("10.5"); }
	 * 
	 * 
	 * @Test(testName = "Verify result for negative value",dataProvider =
	 * "negativeInputData", dataProviderClass = DataProviderTestdata.class) public
	 * void verifyNegativeNumberInput(String input) { verifyInvalidInput(input); }
	 */


