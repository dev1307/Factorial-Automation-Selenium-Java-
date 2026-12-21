package com.qa.factorial.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.factorial.base.BasePage;

public class AboutPage extends BasePage {

	private By aboutLinkM = By.linkText("About");
	private By pageTitle = By.xpath("//*[text()='About the QA interview application']");
	private By allLinksAboutPage = By.xpath("//a[@href]");

	// Constructor
	public AboutPage(WebDriver driver) {
		super(driver);

	}

	// Action Methods
	
	public void aboutPageTitle() {
		WebElement aboutTitle = driver.findElement(pageTitle);
		boolean isAboutPageloaded =isVisible(aboutTitle);
		
	
	}
	public int numberOfLinks() {
		List<WebElement> links = new ArrayList<WebElement>();
		links = driver.findElements(allLinksAboutPage);
		int totalLink = links.size();
		return totalLink;
	}

	public List<String> linkName() {
		List<String> linksName = new ArrayList<String>();
		List<WebElement> links = driver.findElements(allLinksAboutPage);
		for (WebElement name : links) {
			String text = name.getText().trim();
			linksName.add(text);

		}
		return linksName;
	}
}
