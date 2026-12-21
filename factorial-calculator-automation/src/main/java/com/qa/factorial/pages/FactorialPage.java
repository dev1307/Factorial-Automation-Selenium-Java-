package com.qa.factorial.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.qa.factorial.base.BasePage;

public class FactorialPage extends BasePage {
	@FindBy(id = "number") // Number input box
	private WebElement numberInput;

	@FindBy(id = "getFactorial") // calculate button
	private WebElement calculateButton;

	@FindBy(css = "[id=resultDiv]") // Result message display
	private WebElement resultMessage;
	@FindBy(linkText = "About") // About Link
	private WebElement aboutLink;

	@FindBy(linkText = "Terms and Conditions") // Terms and Conditions link
	private WebElement tcLink;

	@FindBy(xpath = "//*[@href='/terms']") // Privacy link
	private WebElement privacyLink;

	@FindBy(xpath = "//*[text()='Qxf2 Services']") // Qxf2 service link
	private WebElement qxf2ServicesLink;

	// Constructor
	public FactorialPage(WebDriver driver) {
		super(driver);
	}

	// Actions Method

	public void enterNumber(String number) // Method to input in input text box
	{
		type(numberInput, number);

	}

	public void clickCalculate() // Method to click calculate button
	{
		click(calculateButton);
		;
	}

	public String getResultMessage() // Method to get result message
	{

		return resultMessage.getText().trim();

	}

	public boolean isResultDisplayed() // Method to check result message is displayed or not
	{
		try {
			return isTextPresent(resultMessage);
		} catch (Exception e) {

		}
		return false;
	}

	public boolean isTextBoxEnabled() // Method to check input text box Present and Clickable
	{
		return isClickable(numberInput);
	}

	public boolean isCalculateButtonEnabled() // Method to check calculate button Present and Clickable
	{
		return isClickable(calculateButton);
	}

	public String getPlaceHoldertext() // Method to get input box placeholder text
	{
		return numberInput.getDomAttribute("placeholder");
	}

	public String getPageTitle() // Method to get page title
	{
		return driver.getTitle();
	}

	public String getCurrentUrl() // Method to get application URL
	{
		return driver.getCurrentUrl();
	}

	public boolean isAboutLinkDisplayed() // Method to check about link Present and Clickable
	{
		return isClickable(aboutLink);
	}

	public boolean isTermsLinkDisplayed() // Method to check t&C link Present and Clickable
	{
		return isClickable(tcLink);
	}

	public boolean isPrivacyLinkDisplayed()// Method to check privacy link Present and Clickable
	{
		return isClickable(privacyLink);
	}

	public void clickAboutLink() {
		click(aboutLink);
	}

}
