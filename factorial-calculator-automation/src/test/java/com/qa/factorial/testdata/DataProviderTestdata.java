package com.qa.factorial.testdata;
import org.testng.annotations.DataProvider;

import com.qa.factorial.utils.ExcelUtil;

public class DataProviderTestdata {
	
	@DataProvider(name = "factorialData")
	public  Object[][] factorialData() {
		return new Object[][] { { "4", "24" }, { "5", "120" }, { "6", "720" },{ "7", "5040" } ,{ "8", "40320" }, { "9", "362880" },
				{ "10", "3628800" }

		};
	}
	@DataProvider(name = "boundryValue")
	public static Object[][] minBoundryValue() {
		return new Object[][] { { "0", "1" }, { "1", "1" } };
	}
	
	@DataProvider(name = "maximum allowed number")
	public static Object[][] maxData() {
		return new Object[][] {{"992"} };
	}
	
	@DataProvider(name = "largeNumber")
	public static Object[][] maxBoundaryValue() {
		return new Object[][] { { "999", "" }, { "1000", "" } };
	}
	
	@DataProvider(name="negativeInputData")
	public Object[][] negativeInput(){
		String filePath= "D:\\Devesh\\Full stack Automation testing Growskill It\\factorial-calculator-automation\\src\\test\\resources\\NegativeTestingData.xlsx";
		return ExcelUtil.getExcelData(filePath, "Sheet1");
	}
	@DataProvider(name="Detected bug")
	public static Object[][] negativeInputDetectedBug(){
		return new Object[][] {{"-5","Please enter an integer"}};
		
	}

}
