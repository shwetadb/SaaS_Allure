package saas.tests;

import java.io.IOException;

import org.testng.annotations.*;

import saas.base.BaseTest;
import saas.pages.LoginPage;
import saas.pages.NewRequestPage;


public class SaaS03_NewRequestTest extends BaseTest {
    public NewRequestPage req;
	public LoginPage login;
    
    @BeforeMethod
    public void excutebefore() throws IOException {
    	login = new LoginPage(page);
        req = new NewRequestPage(page, properties);
    }
    
    
    

    @Test(priority = 0, description = "Searching requested Organization and back to Request page")
    public void checkSearchRequestTest() {
    	login.ValidSAUser();
    	req.backToReq();
    }
    
    
    @Test(priority = 1, description = "Checking the Organization is accepted")
    public void checkApproveOrganization() {
    	login.ValidSAUser();
    	req.approveOrg();
    }
    
    
    @Test(priority = 2, description = "Checking the Organization is rejected")
    public void checkRejectOrganization() {
    	login.ValidSAUser();
    	req.rejectOrg();
    }
    
    
    @Test(priority = 3, description = "Checking the Rejected Organization is accepted")
    public void checkApproveRejectedOrg() {
    	login.ValidSAUser();
    	req.approveRejectedOrg();
    }

}
