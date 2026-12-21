package com.qa.factorial.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.factorial.utils.ConfigReader;

public class BasePage {
	protected WebDriver driver;
	protected WebDriverWait wait;
	protected ConfigReader config;

	// Parameterized Constructor
	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.config = new ConfigReader();
		int explicitWait = config.getExplicitWait();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
		PageFactory.initElements(driver, this);

		/*
		 * helps initialize elements declared with @FindBy in page classes. driver tells
		 * Selenium which browser to use. this means the current page
		 */
	}

	// Check whether element is visible
	public boolean isVisible(WebElement locator) {

		wait.until(ExpectedConditions.visibilityOf(locator));
		return true;

	}

	// Check whether element is present and enabled/clickable
	public boolean isClickable(WebElement locator) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(locator));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	// Common click action
	public void click(WebElement locator) {
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	// Common type action
	public void type(WebElement locator, String text) {
		wait.until(ExpectedConditions.visibilityOf(locator));
		locator.clear();
		locator.sendKeys(text);
	}
	// Text Present 
	public boolean isTextPresent(WebElement locator) {
        return wait.until(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver webDriver) {
                return !locator.getText().trim().isEmpty();
            }
        });
    }
}
