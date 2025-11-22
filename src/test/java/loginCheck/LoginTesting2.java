package loginCheck;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.bouncycastle.oer.its.ieee1609dot2.basetypes.PublicVerificationKey;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.constants.Browser;
import com.ui.pages.HomePage;
import com.ui.pages.LoginPage;
import com.utility.BrowserUtility;

public class LoginTesting2 {
	
	public static void main(String[] args) {
	
		HomePage homePage = new HomePage(Browser.EDGE);
		LoginPage loginPage = homePage.goToLoginPage();	
		loginPage.doLoginWith("fesetad411@chaineor.com", "Password");	
	}
	
}
