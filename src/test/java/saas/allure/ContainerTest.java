package saas.allure;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import saas.base.BaseTest;
import saas.pages.ContainerizationPage;
import saas.pages.LoginPage;

public class ContainerTest extends BaseTest {
	public  ContainerizationPage container;
	public LoginPage login;
	
	@BeforeMethod
	public void excutebefore() throws IOException {
		login = new LoginPage(page);
		container = new ContainerizationPage(page);
	}
	
	@Test(priority = 0, description ="Checking Container Test")
	public void ContainerTesting() throws InterruptedException {
		login.ValidAdminUser();
		container.testContainer();
	}

}
