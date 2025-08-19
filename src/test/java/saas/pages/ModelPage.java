package saas.pages;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

import junit.framework.Assert;
import saas.base.BaseTest;
import saas.tests.DataReader;

public class ModelPage extends BaseTest {
	 private Page mod;
	 public DataReader data;
	 
	 private String dashboard = "//div[@class='Sidebar_navLinks__wuuTP Sidebar_navLinksmob__Bw7fU']//div[2]//div[1]//div[1]//img[1]";
	 private String Expand = "(//img[@alt='Up Arrow'])[3]";
	 private String model_Tab = "(//button[normalize-space()='Models'])[1]";
	 private String Search = "//input[@class='ModelsPage_search_bar__wIh9q form-control']";
	 private String Test = "//button[normalize-space()='Test']";
	 private String icon_test = "(//img[@title='Test Model'])";
//	 private String Edit = "//img[@title='Edit Model']";
	 private String Status = "//input[@type='checkbox']";
	 private String verify = "//*[@class='btn btn-link btn-sm']";
//	 private String key = "//*[@id=\"cell-4-1\"]/div/span";
	 private String Pop_up= "//div[@class='swal2-html-container']";
	 private String OKbtn= "//button[normalize-space()='OK']";
	 private String CreateModbtn= "//button[normalize-space()='Create New Model']";
//	 private String UpdatenewMobbtn= "//button[text()='Update New Models']";
	 private String providerDD= "//select[@name='provider']";
	 private String SelectModDD= "//select[@class='Model_inputStyle__OUQ0r Model_light__x9H4D']";
	 private String costLimit= "//input[@placeholder='Enter cost limit']";
	 private String apiKey= "//input[@placeholder='API Key']";
	 private String saveModel = "//button[normalize-space()='Save Model']";
	 private String yesBtn = "//button[normalize-space()='Yes']";
	 private String generateBtn = "//button[normalize-space()='Generate']";
	 private String next = "//button[@id='pagination-next-page']//*[name()='svg']";
	 
	 
	 
	 public ModelPage(Page mod) {
	    	this.mod = mod;
	    };

//	    Test 0 Correct
	 public void ExpandSearch(String se) throws InterruptedException {
		 mod.click(dashboard);
		 System.out.println("dash");
		 mod.waitForLoadState(LoadState.NETWORKIDLE);
//		 mod.click(Expand);
//		 System.out.println("expand");
		 mod.click(model_Tab);
		 System.out.println("model");
		 Thread.sleep(10000);
		 mod.click(Search);
		 mod.fill(Search, se );  
	 }
	 
	 public void checkKey() {
		 mod.click(verify);
//		 String keys = mod.textContent(key);
	 }
	 

	 
	 
//	    Test 1 Correct
	 public void verifyAllKeysAndURLs() throws InterruptedException {
		    mod.click(dashboard);
		    System.out.println("dash");
		    mod.waitForLoadState(LoadState.NETWORKIDLE);
			 mod.click(Expand);
			 System.out.println("expand");
			 Thread.sleep(10000);
		    mod.click(model_Tab);
		    System.out.println("model");
		    Thread.sleep(10000);

		    int globalIndex = 1;
		    boolean hasNextPage = true;

		    while (hasNextPage) {
		        Locator icons = mod.locator(icon_test);
		        int count = icons.count();

		        for (int localIndex = 0; localIndex < count; localIndex++) {
		        	String dynamicXpath = "(//div[starts-with(@id, 'cell-1-')]/div)[" + (localIndex + 1) + "]";
		            String modelname = mod.textContent(dynamicXpath);	            
//		            System.out.println("Testing row " + globalIndex + "- " +modelname);
		            Locator currentIcon = icons.nth(localIndex);
		            currentIcon.click();

		            Locator popup = mod.locator(Pop_up);
		            String text = popup.textContent();

		            System.out.println(modelname + ": " + text);
//		            Assert.assertEquals(text, "API key and URL are correct.");

		            Locator okButton = mod.locator(OKbtn);
		            okButton.click();

		            Thread.sleep(500);
		            globalIndex++;
		        }

		        Locator nextButton = mod.locator(next);
		        if (nextButton.isEnabled()) {
		            nextButton.click();
//		            System.out.println("Clicked next page");
		            mod.waitForLoadState(LoadState.NETWORKIDLE);
		            Thread.sleep(3000);
		        } else {
		            hasNextPage = false;
		            System.out.println("No more pages.");
		        }
		    }
		}

	 


	 

//	 Test 2
	 
	 public String ChangeStatusForAssignedModel(String txt) throws InterruptedException {
		 ExpandSearch(txt);
		 boolean isChecked = mod.locator(Status).isChecked();
		 System.out.println("isChecked " + isChecked);	
			 mod.click(Status);
			 if(mod.isVisible(Pop_up)) {
				 String Pop_txt = mod.textContent(Pop_up);
				 mod.click(OKbtn);
				 return Pop_txt; 
			 }else {
				 return "no popup";
			 }
			 
	 }
	 public String ChangeStatusForDisabledModel(String txt) throws InterruptedException {
		 Thread.sleep(10000);
		 mod.fill(Search, txt );  
		 Thread.sleep(10000);
		 String Pop_txt="";
		 Thread.sleep(10000);
		 System.out.println("Status " + Status);
		 boolean isChecked = mod.locator(Status).isChecked();
		 
		 System.out.println("isChecked " + isChecked);
		 if(isChecked) {
			 System.out.println("The Status is already active");
		 }else {
			 mod.click(Status);
			 Pop_txt = mod.textContent(Pop_up);	
			 mod.click(OKbtn);

		 }
		 return Pop_txt;
	 }
	 

	 
//Test 3 Correct	 
	 public void createModel() throws InterruptedException {
		    mod.waitForLoadState(LoadState.NETWORKIDLE);
		    mod.click(dashboard);
		    System.out.println("dash");

		    mod.waitForLoadState(LoadState.NETWORKIDLE);
		    mod.click(Expand);
		    mod.waitForLoadState(LoadState.NETWORKIDLE);
		    Thread.sleep(5000); // Adjust as needed

		    System.out.println("expand");
		    mod.click(model_Tab);
		    System.out.println("model");

		    mod.click(CreateModbtn);
		    mod.waitForSelector(providerDD);

		    String provider = "";
		    try {
		        provider = selectRandomOptionwithoutdisabled(mod, providerDD);
		        selectRandomOptionwithoutdisabled(mod, SelectModDD);
		    } catch (Exception e) {
		        System.out.println("Dropdown selection failed: " + e.getMessage());
		        Assert.fail("Dropdown selection failed.");
		    }

		    try {
		        if (mod.isVisible(Pop_up)) {
		            String Pop_txt = mod.textContent(Pop_up);
		            System.out.println("Popup appeared: " + Pop_txt);
		            mod.click(OKbtn);
		            return;
		        }
		    } catch (Exception e) {
		        System.out.println("Popup check failed: " + e.getMessage());
		    }

		    mod.fill(costLimit, "100");

		    String apiKeyValue = DataReader.getJsonData(provider);
		    try {
		        if (apiKeyValue != null && !apiKeyValue.isEmpty() && !mod.isVisible(generateBtn)) {
		            mod.fill(apiKey, apiKeyValue);
		            System.out.println("Filled API Key for provider: " + provider);
		        } else {
		            System.out.println("API Key not available or generate button visible. Clicking Generate button.");
		            mod.click(generateBtn);
		            
		        }
		        try {
		            mod.waitForSelector(Test);
		            mod.click(Test);
		            System.out.println("Clicked Test button");

		            mod.waitForSelector(OKbtn);
		            mod.click(OKbtn);
		            System.out.println("Clicked OK button");

		            mod.waitForSelector(saveModel);
		            mod.click(saveModel);
		            System.out.println("Clicked Save button");

		            if (mod.isVisible(yesBtn)) {
		                mod.waitForSelector(yesBtn);
		                mod.click(yesBtn);  // ✅ Correct method
		                System.out.println("Clicked Yes button");
		                mod.click(OKbtn);
		            } else {
		                System.out.println("Yes button not visible.");
		            }

		            System.out.println("Model creation completed for provider: " + provider);
		        } catch (Exception e) {
		            e.printStackTrace();
		            Assert.fail("Model creation failed: " + e.getMessage());
		        }
		    } catch (Exception e) {  // <--- this was missing
		        e.printStackTrace();
		        Assert.fail("API Key handling or generate button failed: " + e.getMessage());
		    }
		}

	 
	 

}
