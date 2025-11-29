package com.utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.constants.Browser;

public class BrowserUtility {
	private WebDriver driver;
	
	public BrowserUtility(WebDriver driver) {
		super();
		this.driver = driver;	//initialize the instance variable driver(null) !!
	}
	
	public BrowserUtility(String browserName) {
		if(browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else {
			System.err.print("Invalis Browser Name....");
		}
	}
	
	public BrowserUtility(Browser browserName) {
		if(browserName == Browser.CHROME) {
			driver = new ChromeDriver();
		}
		else if(browserName == Browser.EDGE) {
			driver = new EdgeDriver();
		}
		else if(browserName == Browser.FIREFOX) {
			driver = new FirefoxDriver();
		}
	}
	
	public void goToWebsite(String url) {
		driver.get(url);
	}
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}
	public void clickOn(By locator) {
		WebElement emailElement = driver.findElement(locator);
		emailElement.click();
	}
	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

	public void enterText(By loc, String text) {
		WebElement element = driver.findElement(loc);
		element.sendKeys(text);
	}
	
	public String getVisibilityText(By locator) {
		WebElement element = driver.findElement(locator);
		return element.getText();
	}
	
	public static String getLocator(String LocatorText, String val) {
		String result = null;
		result = LocatorText.replace("eleValue", val);
		
		return result;
	}
}
