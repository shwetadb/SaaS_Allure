package saas.pages;

import static org.testng.Assert.assertEquals;

import java.util.Properties;
import java.util.Random;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.LoadState;

import saas.base.BaseTest;

public class RegistrationPage extends BaseTest {
    private Page registp;
    private Properties prop;

    // Locators
    private String field_orgName = "//input[@id=':r5:']";
    private String field_adminName = "//input[@id=':r6:']";
    private String field_adminEmail = "//input[@id=':r7:']";
    private String field_add = "//textarea[@id=':r8:']";
    private String drop_cont = "//div[@id=':r9:']";
    private String drop_state = "//div[@id=':rb:']";
    private String drop_city = "//div[@id=':rd:']";
    private String field_mbNo = "//input[@id=':rf:']";
    private String field_limit = "//input[@id=':rg:']";
    private String field_projNo = "//input[@id=':ri:']";
    private String field_adminNo = "//input[@id=':rj:']";
    private String field_userNo = "//input[@id=':rk:']";
    private String btn_cancel = "//button[normalize-space()='Cancel']";
    private String btn_regist = "//button[normalize-space()='Register Organization']";
    private String error = "//div[@class='MuiAlert-message css-127h8j3']";

    public RegistrationPage(Page registp, Properties prop) {
        this.registp = registp;
        this.prop = prop;
    }



    // Registration process
    public void validRegist() {
        registp.fill(field_orgName, prop.getProperty("ORGANIZATION_NAME"));
        	System.out.println("1");
        registp.fill(field_adminName, prop.getProperty("ADMIN_NAME"));
    		System.out.println("2");
        registp.fill(field_adminEmail, prop.getProperty("ADMIN_EMAIL"));
        	System.out.println("3");
        registp.fill(field_add, prop.getProperty("ADDRESS"));
        	System.out.println("4");
        registp.click(drop_cont);
        registp.waitForLoadState(LoadState.NETWORKIDLE);
        randomOptionSelection();
        	System.out.println("5");
        registp.click(drop_state);
        registp.waitForLoadState(LoadState.NETWORKIDLE);
        randomOptionSelection();	
        	System.out.println("6");
        registp.click(drop_city);
        registp.waitForLoadState(LoadState.NETWORKIDLE);
        randomOptionSelection();
        	System.out.println("7");
        registp.fill(field_mbNo, prop.getProperty("MOBILE_NO"));
        	System.out.println("8");
        registp.fill(field_limit, prop.getProperty("USAGE_LIMIT"));
        	System.out.println("9");
        registp.fill(field_projNo, prop.getProperty("NO_OF_PROJECTS"));
        	System.out.println("pro no");
        registp.fill(field_adminNo, prop.getProperty("NO_OF_ADMIN"));
        	System.out.println("10");
        registp.fill(field_userNo, prop.getProperty("NO_OF_USER"));
        	System.out.println("11");
        registp.click(btn_regist);
        	System.out.println("12");
    	Response apiResponse = registp.waitForResponse(
    			"https://app-llminsight-api-saas.azurewebsites.net/api/saas_request_organization",
    		    () -> {
    		    	registp.click(btn_regist);   
    		    	System.out.println("13");
    		    	System.err.println(registp.innerText(error));
    		    }
    		);
    	int status = apiResponse.status();
    	assertEquals(status, 201, "Registration API response is not 200");

    	if (status == 201) {
    	    System.out.println("Test Passed: Registration of Organization responded with status 201.");
    	} else {
    	    System.out.println("Test Failed: API response status is " + status);
    	    System.err.println(registp.innerText(error));
    	}

    }
    
    
    
    // Registration process
    public void registToReject() {
        registp.fill(field_orgName, prop.getProperty("REJECT_ORGANIZATION"));
        	System.out.println("1");
        registp.fill(field_adminName, prop.getProperty("REJ_ADMIN_NAME"));
    		System.out.println("2");
        registp.fill(field_adminEmail, prop.getProperty("REJ_ADMIN_EMAIL"));
        	System.out.println("3");
        registp.fill(field_add, prop.getProperty("REJ_ADDRESS"));
        	System.out.println("4");
        registp.click(drop_cont);
        registp.waitForLoadState(LoadState.NETWORKIDLE);
        randomOptionSelection();
        	System.out.println("5");
        registp.click(drop_state);
        registp.waitForLoadState(LoadState.NETWORKIDLE);
        randomOptionSelection();	
        	System.out.println("6");
        registp.click(drop_city);
        registp.waitForLoadState(LoadState.NETWORKIDLE);
        randomOptionSelection();
        	System.out.println("7");
        registp.fill(field_mbNo, prop.getProperty("REJ_MOBILE_NO"));
        	System.out.println("8");
        registp.fill(field_limit, prop.getProperty("REJ_USAGE_LIMIT"));
        	System.out.println("9");
        registp.fill(field_projNo, prop.getProperty("NO_OF_PROJECTS"));
        	System.out.println("pro no");
        registp.fill(field_adminNo, prop.getProperty("REJ_NO_OF_ADMIN"));
        	System.out.println("10");
        registp.fill(field_userNo, prop.getProperty("REJ_NO_OF_USER"));
        	System.out.println("11");
        registp.click(btn_regist);
        	System.out.println("12");
    	Response apiResponse = registp.waitForResponse(
    			"https://app-llminsight-api-saas.azurewebsites.net/api/saas_request_organization",
    		    () -> {
    		    	registp.click(btn_regist);   
    		    	System.out.println("13");
    		    	System.err.println(registp.innerText(error));
    		    }
    		);
    	int status = apiResponse.status();
    	assertEquals(status, 201, "Registration API response is not 200");

    	if (status == 201) {
    	    System.out.println("Test Passed: Registration of Organization responded with status 201.");
    	} else {
    	    System.out.println("Test Failed: API response status is " + status);
    	    System.err.println(registp.innerText(error));
    	}

    }
    
    
    public void randomOptionSelection() {
        registp.waitForSelector("ul[role='listbox']");
        Locator options = registp.locator("ul[role='listbox'] > li");
        int count = options.count();
        int randomIndex = new Random().nextInt(count);
        options.nth(randomIndex).click();
    }
}
