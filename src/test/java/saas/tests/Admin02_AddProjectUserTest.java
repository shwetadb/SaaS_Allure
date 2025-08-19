package saas.tests;

import java.io.IOException;
import org.testng.annotations.*;

import saas.base.BaseTest;
import saas.pages.AddProjectsUserPage;
import saas.pages.LoginPage;



public class Admin02_AddProjectUserTest extends BaseTest {
    public AddProjectsUserPage addpro;
	public LoginPage login;
    
    @BeforeMethod
    public void excutebefore() throws IOException {
    	login = new LoginPage(page);
    	addpro = new AddProjectsUserPage(page, properties);
    }
    
    
    

    @Test(priority = 0, description = "Add Project to Organization")
    public void checkAddProjectTest() {
    	login.ValidAdminUser();
    	addpro.AddProject();
    }
    
    
    @Test(priority = 1, description = "Add User to Project")
    public void checkAddUserTest() {
    	login.ValidAdminUser();
    	addpro.AddUser();
    }

}
