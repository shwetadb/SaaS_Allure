package saas.tests;

import java.io.IOException;

import org.junit.Assert;
import org.testng.annotations.*;

import saas.base.BaseTest;
import saas.pages.LoginPage;
import saas.pages.ModelPage;

public class SaaS05_ModelTest extends BaseTest {
	
	public  ModelPage model;
	public LoginPage login;
	public DataReader data;
	
	@BeforeMethod
	public void excutebefore() throws IOException {
		login = new LoginPage(page);
		model = new ModelPage(page);
		data = new DataReader();
	}
	
	@Test(priority = 0, description ="checking search key and expand")
	public void ExpandSearch() throws InterruptedException {
		login.ValidSAUser();
		model.ExpandSearch("gpt");	
  }
	
	
	
//	@Test(priority = 1, description ="Test the URL and Key the Model")
//	public void Test() throws InterruptedException {
//		login.ValidSAUser();
//		String res= model.verifyKeyandURL("llama2:latest");
//		System.out.println("res "+res);
//		Assert.assertEquals(res, "API key and URL are correct.");  
//		
//	}
	
	@Test(priority = 1, description = "Test the URL and Key the Model")
	public void Test() throws InterruptedException {
	    login.ValidSAUser();
	    model.verifyAllKeysAndURLs();
	}

	
	@Test(priority = 2, description ="Check the status of Model and change the status")
	public void Checkstatus() throws InterruptedException {
		login.ValidSAUser();
		String txt1= model.ChangeStatusForAssignedModel("llama2:latest");
		Assert.assertTrue(
			    txt1.contains("This model is associated with a container, so you cannot disable its status.") || 
			    txt1.contains("no popup")
			);
		String txt2= model.ChangeStatusForDisabledModel("llava:latest");
		Assert.assertTrue(
			    txt2.contains("You cannot activate more than 4 models.") || 
			    txt2.contains("no popup")
			);
	}
	
	@Test(priority = 3, description ="Create a new Model")
	public void createmodel() throws InterruptedException {
		login.ValidSAUser();
		model.createModel();
		
	}


}
