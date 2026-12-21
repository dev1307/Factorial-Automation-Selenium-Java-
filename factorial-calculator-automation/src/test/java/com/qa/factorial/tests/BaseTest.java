package com.qa.factorial.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.qa.factorial.utils.ConfigReader;
import com.qa.factorial.utils.PageObjectManager;

public class BaseTest {
	protected WebDriver driver;
	protected PageObjectManager pageManager;
	protected ConfigReader config;

	public WebDriver getDriver() {
		return driver;
	}

	@BeforeMethod
	@Parameters("browserName")
	public void setUp(@Optional String browserName) {
		config = new ConfigReader();
		String browser;

		if (browserName != null && !browserName.isEmpty()) {
			browser = browserName;
		} else {
			browser = config.getBrowser();
		}
		System.out.println("Running tests on browser: " + browser);
		String baseURL = config.getBaseUrl();

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		} else {
			throw new RuntimeException("Browser not supported" + browser);
		}
		driver.manage().window().maximize();

		pageManager = new PageObjectManager(driver);
		driver.get(baseURL);

	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
