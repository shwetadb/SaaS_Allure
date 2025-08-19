package saas.tests;


import java.awt.AWTException;
import java.awt.HeadlessException;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import saas.base.BaseTest;
import saas.pages.ContainerizationPage;
import saas.pages.LoginPage;

public class Admin04_ContainerTest extends BaseTest {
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

	
	@Test(priority = 1, description ="Checking Payload Execution")
	public void checkPayloadExecution() throws InterruptedException, HeadlessException, AWTException, IOException, UnsupportedFlavorException {
		login.ValidAdminUser();
		container.copyPayloadAndExecuteCurl();
	}

}
