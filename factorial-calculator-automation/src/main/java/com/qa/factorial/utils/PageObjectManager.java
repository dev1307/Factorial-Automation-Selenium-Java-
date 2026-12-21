package com.qa.factorial.utils;

import org.openqa.selenium.WebDriver;

import com.qa.factorial.pages.AboutPage;
import com.qa.factorial.pages.FactorialPage;

public class PageObjectManager {

	protected WebDriver driver;
	protected FactorialPage factorialPage;
	protected AboutPage aboutPage;

	public PageObjectManager(WebDriver driver) {
		this.driver = driver;
	}

	public FactorialPage getFactorialPage() {
		if (factorialPage == null) {
			factorialPage = new FactorialPage(driver);
		}
		return factorialPage;
	}

	public AboutPage getAboutPage() {
		if (aboutPage == null) {
			aboutPage = new AboutPage(driver);
		}
		return aboutPage;
	}

}
