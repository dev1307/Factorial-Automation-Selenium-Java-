package com.qa.factorial.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.factorial.pages.AboutPage;
import com.qa.factorial.pages.FactorialPage;

public class Class4_AboutPageTest extends BaseTest {

	@Test(testName = "Links Count greater than 5")
	public void verifyLinkCount() {
		FactorialPage fp = pageManager.getFactorialPage();
		boolean isAboutLinkClickable = fp.isAboutLinkDisplayed();
		Assert.assertTrue(isAboutLinkClickable, "About link should be clickable");
		fp.clickAboutLink();
		AboutPage aboutpage = pageManager.getAboutPage();
		int linkcount = aboutpage.numberOfLinks();
		Assert.assertTrue(linkcount > 5, "Links count is less than 5 actual link count is: " + linkcount);
		System.out.println("Result: Link count is greater than 5. Total count is : " + linkcount);

		List<String> linkname = aboutpage.linkName();
		System.out.println("*******Links name********");
		for (String name : linkname) {
			System.out.println("Link name is " + name);
		}
	}

}
