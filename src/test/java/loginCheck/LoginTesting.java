package loginCheck;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.github.dockerjava.api.model.Driver;
import com.utility.BrowserUtility;

public class LoginTesting {
	public static WebDriver driver;
	public static BrowserUtility browserUtility;
	@BeforeSuite
	public static void setup() {
	 driver = new ChromeDriver();
	 browserUtility = new BrowserUtility(driver);  
	 
	 browserUtility.goToWebsite("http://www.automationpractice.pl");
	 browserUtility.maximizeWindow();
	 By signLocator = By.xpath("//a[contains(text(),'Sign')]");
	 browserUtility.clickOn(signLocator);
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	@Test
	public static void login() {
		By emailLocator = By.xpath("//input[@id = 'email']"); 
		browserUtility.clickOn(emailLocator);
		
		browserUtility.enterText(emailLocator, "fesetad411@chaineor.com");
		

		By passwordLocatorBy = By.xpath("//input[@id = 'passwd']");

		browserUtility.clickOn(passwordLocatorBy);
		
		browserUtility.enterText(passwordLocatorBy, "Password");
		
		By loginLocator = By.xpath("//button[@id = 'SubmitLogin']");
		browserUtility.clickOn(loginLocator);
		
		String userValidateXpath = "//a[@class = 'account']/span";
		WebElement uesrvalidaElement = driver.findElement(By.xpath("//a[@class = 'account']/span"));
		String userName = uesrvalidaElement.getText();
		boolean validateUser = uesrvalidaElement.isDisplayed();
		
		assertEquals(userName, "Sandeep Kumar");
		assertEquals(validateUser, true);
	}
	@Test
	public static void loginFailed() {
		setup();
		String emailXpath = "//input[@id = 'email']"; 
		WebElement emailElement = driver.findElement(By.xpath(emailXpath));
		emailElement.click();
		emailElement.sendKeys("fesetad411@chaineor.com");
		
		String passwordXpath = "//input[@id = 'passwd']";
		WebElement passwordElement = driver.findElement(By.xpath(passwordXpath));
		passwordElement.click();
		passwordElement.sendKeys("password");
		
		String loginBtnXpath = "//button[@id = 'SubmitLogin']";
		WebElement loginBtnElement = driver.findElement(By.xpath(loginBtnXpath));
		loginBtnElement.click();
		
		String userValidateXpath = "//a[@class = 'account']/span";
		WebElement uesrvalidaElement = driver.findElement(By.xpath(userValidateXpath));
		String userName = uesrvalidaElement.getText();
		boolean validateUser = uesrvalidaElement.isDisplayed();
		
		
		String alertXpath = "//div[contains(@class, 'alert') and not(@id)]//li";
		WebElement alertCheckElement = driver.findElement(By.xpath(alertXpath));
		String alertText = alertCheckElement.getText();
		assertEquals(alertText, "Authentication failed.");
		assertEquals(validateUser, false);
	}
	
	@AfterSuite
	public static void tearup() {
		//driver.close();
	}
	
	
}
