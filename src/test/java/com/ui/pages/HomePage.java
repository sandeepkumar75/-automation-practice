package com.ui.pages;

import java.util.Properties;

import org.openqa.selenium.By;

import com.constants.Browser;
import static com.constants.Env.*;
import com.utility.BrowserUtility;
import com.utility.JSONUtility;

import io.opentelemetry.api.incubator.propagation.PassThroughPropagator;

import static com.utility.PropertiesUtil.*;

public final class HomePage extends BrowserUtility{
	
//	private static final By SIGN_IN_LINK_LOCATOR = By.xpath("//a[contains(text(),'Sign')]");
	 static String signinLocator = "//a[contains(text(),'eleValue')]"; 
	 static String finalSignin = getLocator(signinLocator, "Sign");
	 private static final By SIGN_IN_LINK_LOCATOR = By.xpath(finalSignin);
	
	 public HomePage(Browser browser) {
		super(browser);
//		goToWebsite("http://www.automationpractice.pl");	//Direct passing the url.
//		goToWebsite(readProperty(QA, "URL"));				//Through Property file.
		goToWebsite(JSONUtility.readJSON(QA));				//Through JSON file.
	}
	
	public LoginPage goToLoginPage() {
		clickOn(SIGN_IN_LINK_LOCATOR);
		LoginPage loginPage = new LoginPage(getDriver());
		return loginPage;
	}
}
