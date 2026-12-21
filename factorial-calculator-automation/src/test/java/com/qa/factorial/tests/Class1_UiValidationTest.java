package com.qa.factorial.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.factorial.pages.FactorialPage;

public class Class1_UiValidationTest extends BaseTest {

	@Test(testName = "Verify all Ui element present and clickable on Factorial page")
	public void verifyAllPageElementsAreDisplayed() {
		FactorialPage factorialPage = pageManager.getFactorialPage();
		Assert.assertTrue(factorialPage.isTextBoxEnabled(), "Number input box should be present and clickable");
		Assert.assertTrue(factorialPage.isCalculateButtonEnabled(), "Calculate button should be present and clickable");
		Assert.assertTrue(factorialPage.isAboutLinkDisplayed(), "About link should be present and clickable");
		Assert.assertTrue(factorialPage.isTermsLinkDisplayed(),
				"Terms & Condition link should be present and clickable");
		Assert.assertTrue(factorialPage.isPrivacyLinkDisplayed(), "Privacy link should be present and clickable");
		System.out.println("Result: All elements (Textbox, Calculate Button, About, Terms and Condition and Privacy Link)  are present and clcikable");
	}

}
