package saas.tests;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import saas.base.BaseTest;
import saas.pages.ContainerizationPage;
import saas.pages.LoginPage;

public class SaaS06_ContainerTest extends BaseTest {
	public  ContainerizationPage container;
	public LoginPage login;
	
	@BeforeMethod
	public void excutebefore() throws IOException {
		login = new LoginPage(page);
		container = new ContainerizationPage(page);
	}
	
	@Test(priority = 0, description ="Checking Container Test")
	public void checkContainerTesting() throws InterruptedException {
		login.ValidSAUser();
		container.testContainer();
	}

}
