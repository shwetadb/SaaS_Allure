package saas.tests;

import org.testng.annotations.Test;
import saas.base.BaseTest;

public class SaaS02_LoginTest extends BaseTest {
	 
		@Test(priority = 0, description ="Login with the valid user to the site")
		public void verifyWithvalidUser() {
		login.ValidSAUser();
		}
		
		@Test(priority = 1, description ="Login with the Invalid user to the site")
		public void verifyWithInvalidUser() {
		login.InValidUser();
		}




}
