package saas.tests;

import java.io.IOException;

import org.testng.annotations.*;

import saas.base.BaseTest;
import saas.pages.LoginPage;
import saas.pages.VerifyCostPage;

public class Admin08_VerifyCostTest extends BaseTest {
 
	private LoginPage login;
	private VerifyCostPage Costing;
	public DataReader data;


	@BeforeMethod
	public void excutebefore() throws IOException {
		login = new LoginPage(page);
    	Costing = new VerifyCostPage(page);
    }
 
	
    @Test(priority = 0, description = "Verify cost update after chat with all dropdown models")
    public void testVerifyCostingAfterChatForAllModels() {
    	login.ValidAdminUser();
//    	Costing.verifyCostUpdateForAllDropdownModels("Visionary Dynamics International");
    	Costing.verifyCostUpdateForAllDropdownModels(DataReader.getJsonData("projName"));

    }
}
