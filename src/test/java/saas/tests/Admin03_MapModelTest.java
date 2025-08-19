package saas.tests;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import saas.base.BaseTest;
import saas.pages.LLMMappingPage;
import saas.pages.LoginPage;

public class Admin03_MapModelTest extends BaseTest {
    public LLMMappingPage model;
	public LoginPage login;
    
    @BeforeMethod
    public void excutebefore() throws IOException {
    	login = new LoginPage(page);
    	model = new LLMMappingPage(page, properties);
    }
    
    
    

    @Test(priority = 0, description = "Add Project with model")
    public void checkAddProjectWithModel() {
    	login.ValidAdminUser();
    	model.AddProjectWithModel();
    }
    

    @Test(priority = 1, description = "Add Model to Project")
    public void checkAddModelToProject() {
    	login.ValidAdminUser();
    	model.AddModel();
    }
}
