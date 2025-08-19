package saas.tests;

import org.testng.annotations.Test;

import saas.base.BaseTest;

public class Admin01_LoginTest extends BaseTest {

	@Test(priority = 0, description ="Login with the valid Admin to the site")
	public void verifyWithvalidAdmin() {
	login.ValidAdminUser();
	}
}
