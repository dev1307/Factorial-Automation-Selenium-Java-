package com.qa.factorial.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.factorial.pages.FactorialPage;
import com.qa.factorial.testdata.DataProviderTestdata;

public class Class6_BoundaryValueTesting extends BaseTest {

	@Test(testName = "Minimum boundary value", dataProvider = "boundryValue", dataProviderClass = DataProviderTestdata.class)
	public void verifyMinimunBoundayValue(String input, String expected) {
		FactorialPage fp = pageManager.getFactorialPage();
		fp.enterNumber(input);
		fp.clickCalculate();
		Assert.assertTrue(fp.isResultDisplayed(), "Result message was not displayed for input: " + input);
		String actual = fp.getResultMessage();
		System.out.println("Boundary input " + input + " result: " + actual);
		Assert.assertTrue(actual.contains(expected), "Incorrect response for minimum boundary input: " + input);

	}

	@Test(testName = "Maximum allowed Number",dataProvider = "maximum allowed number", dataProviderClass = DataProviderTestdata.class)
	public void verifyMaximumAllowedNumber(String input) {
		FactorialPage fp = pageManager.getFactorialPage();
		fp.enterNumber(input);
		fp.clickCalculate();
		Assert.assertTrue(fp.isResultDisplayed(), "Out of Maximum range.Maximum allowed number is 991");
		System.out.println(fp.getResultMessage());

	}

	@Test(testName = "Very large number",dataProvider = "largeNumber", dataProviderClass = DataProviderTestdata.class)
	public void verifyLargeNumber(String input, String expected) {
		FactorialPage fp = pageManager.getFactorialPage();
		fp.enterNumber(input);
		fp.clickCalculate();
		Assert.assertTrue(fp.isResultDisplayed(), input + "is out of range .Numbers allowed between 0-991");

	}

}
