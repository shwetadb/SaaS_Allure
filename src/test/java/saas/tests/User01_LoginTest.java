package saas.tests;

import org.testng.annotations.Test;

import saas.base.BaseTest;

public class User01_LoginTest extends BaseTest {

	@Test(priority = 0, description ="Login with the valid User to the site")
	public void verifyWithValidUser() {
	login.ValidUser();
	}

}
