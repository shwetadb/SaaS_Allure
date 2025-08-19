package saas.tests;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import saas.base.BaseTest;
import saas.pages.LoginPage;
import saas.pages.ModelCostingPage;

public class SaaS08_ModelCostTest extends BaseTest {
	   private LoginPage login;
	   private ModelCostingPage costModel;

		@BeforeMethod
		public void excutebefore() throws IOException {
			login = new LoginPage(page);
			costModel = new ModelCostingPage(page);
		}
		

	   @Test(priority = 0, description = "Search with valid model")
	   public void testSearchValidModel() throws InterruptedException {
		   login.ValidSAUser();
		   costModel.searchAndValidateModel("gpt-4.1-mini");
	   }

	   
	   
	   @Test(priority = 1, description = "Search with invalid model")
	   public void testSearchInvalidModel() throws InterruptedException {
		   login.ValidSAUser();
		   costModel.searchAndValidateNoRecords("InvalidModel123");
	   }

	   
	   @Test(priority = 2, description = "Apply date filter")
	   public void testDateFilter() throws InterruptedException {
		   login.ValidSAUser();
		   costModel.applyDateFilterAndValidate("07-05-2025", "07-27-2025");
	   }


	   @Test(priority = 3, description = "Apply random model filter")
	   public void testApplyRandomModelFilter() throws InterruptedException {
		   login.ValidSAUser();
		   costModel.applyRandomModelFilterAndValidate();
	   }

	   
	   @Test(priority = 4, description = "Download invoice")
	   public void testDownloadInvoice() throws InterruptedException {
		   login.ValidSAUser();
		   costModel.downloadRandomInvoice();
	   }

	   
	   @Test(priority = 5, description = "Download logs")
	   public void testDownloadLogs() throws InterruptedException {
		   login.ValidSAUser();
		   costModel.downloadLogs();
	   }

	}

