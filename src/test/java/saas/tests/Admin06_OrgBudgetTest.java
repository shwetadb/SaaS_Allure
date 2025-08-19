package saas.tests;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import saas.base.BaseTest;
import saas.pages.LoginPage;
import saas.pages.OrganizationBudgetPage;



public class Admin06_OrgBudgetTest extends BaseTest {
	public  OrganizationBudgetPage budget;
	public LoginPage login;

	@BeforeMethod
	public void excutebefore() throws IOException {
		login = new LoginPage(page);
		budget = new OrganizationBudgetPage(page, properties);
	}
	
	
	@Test(priority = 0, description ="Checking set Organization alert")
	public void checkSetOrgAlert() throws InterruptedException {
		login.ValidAdminUser();
		budget.addAlertOrg();
	}
	
	
	
	@Test(priority = 1, description ="Checking set Model alert")
	public void checkSetModelAlert() throws InterruptedException {
		login.ValidAdminUser();
		budget.addAlertModel();
	}
	
	
	
	@Test(priority = 2, description ="Checking set Project alert")
	public void checkSetProjectAlert() throws InterruptedException {
		login.ValidAdminUser();
		budget.addAlertProj();
	}
	
}
