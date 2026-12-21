package com.qa.factorial.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.factorial.pages.FactorialPage;
import com.qa.factorial.testdata.DataProviderTestdata;

public class Class3_FactorialTests extends BaseTest {

	@Test(testName = "Factorial of numbers", dataProvider = "factorialData", dataProviderClass = DataProviderTestdata.class)
	public void verifyFactorialFromFourToTen(String input, String expectedFactorial) {
		FactorialPage factorialPage = pageManager.getFactorialPage();
		factorialPage.enterNumber(input);
		factorialPage.clickCalculate();
		Assert.assertTrue(factorialPage.isResultDisplayed(), "Result message was not displayed for input: " + input);

		String actualResult = factorialPage.getResultMessage();

		Assert.assertTrue(actualResult.contains(expectedFactorial),
				"Factorial result mismatch for input: " + input + ". Actual result: " + actualResult);
		System.out.println(actualResult);

	}
}
