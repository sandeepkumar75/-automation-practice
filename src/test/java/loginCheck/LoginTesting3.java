package loginCheck;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.constants.Browser;
import com.ui.pages.HomePage;
import com.ui.pojo.User;

public class LoginTesting3 {
	
	HomePage homePage;
	
	@BeforeMethod(description = "Load the homepage")
	public void setup() {
		homePage = new HomePage(Browser.CHROME);
	}
	
	@Test(description = "Verifies with the valid user", groups = {"e2e", "sanity"},
			dataProviderClass = com.ui.dataProviders.LoginDataProvider.class, dataProvider = "LoginTestDataProvider")
	public  void testLogin(User user) {
 
//		assertEquals(homePage.goToLoginPage().doLoginWith("fesetad411@chaineor.com", "Password").getUserName(), "Sandeep Kumar");
		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(), "Sandeep Kumar");	
		
	}
	

	@Test(description = "Verifies with the valid user", groups = {"e2e", "sanity"},
			dataProviderClass = com.ui.dataProviders.LoginDataProvider.class, dataProvider = "LoginTestCSVDataProvider")
	public  void loginCSVtest(User user) {
 
//		assertEquals(homePage.goToLoginPage().doLoginWith("fesetad411@chaineor.com", "Password").getUserName(), "Sandeep Kumar");
		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(), "Sandeep Kumar");	
		
	}
	
}
