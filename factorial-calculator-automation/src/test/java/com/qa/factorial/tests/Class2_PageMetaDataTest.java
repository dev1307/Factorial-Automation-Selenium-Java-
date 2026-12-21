package com.qa.factorial.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.factorial.pages.FactorialPage;

public class Class2_PageMetaDataTest extends BaseTest {
	@Test(testName = "Verify Input box text")
	public void verifyInputboxText() {
		FactorialPage factorialPage= pageManager.getFactorialPage();
		String actualText= factorialPage.getPlaceHoldertext();
		String expectedText= "Enter an integer";
		Assert.assertTrue(actualText.equals(expectedText), "Input text msimatch");
		System.out.println("Result: Actual input box text - "+actualText +" Expected text - "+expectedText);
	}

	@Test(testName = "Verify application URL")
	public void verifyURL() {
		FactorialPage factorialPage= pageManager.getFactorialPage();
		String applicationURL=factorialPage.getCurrentUrl();
		String expected ="https";
		Assert.assertTrue(applicationURL.contains(expected), "Application URL mismatch");
		System.out.println("Result: Actual Application URL is  - "+ applicationURL + " Expected text in application url - " + expected);
	}
	@Test(testName = "Verify Page title")
	public void verifyPageTitle() {
		FactorialPage factorialPage= pageManager.getFactorialPage();
		String pageTitle= factorialPage.getPageTitle();
		String expected = "Factorial";
		Assert.assertTrue(pageTitle.contains(expected),"Page Title mismatch");
		System.out.println("Result: Actual Page title is  - "+ pageTitle + " Expected text in page title - "+ expected);
	}
	
	

}
