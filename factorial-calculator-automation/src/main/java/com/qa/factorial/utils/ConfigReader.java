package com.qa.factorial.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	private Properties property;

	public ConfigReader() {
		property = new Properties();

		try {
			FileInputStream file = new FileInputStream("D:\\Devesh\\Full stack Automation testing Growskill It\\factorial-calculator-automation\\src\\test\\resources\\config.properties");
			property.load(file);
			file.close();
		} catch (Exception e) {
			throw new RuntimeException("Unable to read config.properties file:" + e.getMessage());
		}
	}

	public String getProperty(String key) {
		String value = property.getProperty(key);
		if (value == null) {
			throw new RuntimeException("Property not found in config.properties: " + key);
		}
		return value.trim();

	}

	public String getBaseUrl() {
		return getProperty("base.url");
	}

	public String getBrowser() {
		return getProperty("browser");
	}

	public int getImplicitWait() {
		return Integer.parseInt(getProperty("implicit.wait"));
	}

	public int getExplicitWait() {
		return Integer.parseInt(getProperty("explicit.wait"));
	}

}
