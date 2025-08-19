package saas.pages;

import java.util.Properties;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

import junit.framework.Assert;
import saas.base.BaseTest;

public class NewRequestPage extends BaseTest {
    private Page reqp;
    private Properties prop;
    
//    Locators
//	private String addOrg = "//div[contains(@class,'Sidebar_sidebar__86IlD Sidebar_sidebarmob__u8tTB')]//div[1]//div[1]//div[1]//img[1]";
	private String btn_yes = "//button[normalize-space()='Yes']";
//	private String btn_no = "//button[@class='swal2-cancel swal2-styled']";
	private String btn_ok = "//button[normalize-space()='OK']";
	private String btn_submit = "//button[normalize-space()='Submit']";
	private String field_reason = "//textarea[@id='swal2-textarea']";
	private String field_search = "//input[@placeholder='Search organizations...']";
//  New Request
	private String tab_req = "//button[normalize-space()='New Request']";
		private String org = "//div[@id='row-0']";
	private String btn_back = "//button[normalize-space()='Back']";
	private String btn_approve = "//button[normalize-space()='Approve']";
	private String btn_reject = "//button[normalize-space()='Reject']";
//	Active
	private String tab_active = "//button[normalize-space()='Active']";
	private String acptOrgName = "(//div[@id='cell-1-undefined'])[1]";
//	Reject
	private String tab_reject = "//button[normalize-space()='Rejected Request']";
	
	
	
	
    public NewRequestPage(Page reqp, Properties prop) {
        this.reqp = reqp;
        this.prop = prop;
    }
    
    
    
    public void approveOrg() {
    	reqp.click(tab_req);
    		System.out.println("1");
    	reqp.waitForLoadState(LoadState.NETWORKIDLE);
    	reqp.fill(field_search, prop.getProperty("ORGANIZATION_NAME"));
    		System.out.println("2");
    	reqp.click(org);
    		System.out.println("3");
    	reqp.waitForLoadState(LoadState.NETWORKIDLE);
    	reqp.click(btn_approve);
    		System.out.println("4");
    	reqp.click(btn_yes);
    	reqp.waitForLoadState(LoadState.NETWORKIDLE);
    		System.out.println("5");
    	reqp.click(btn_ok);
        reqp.waitForLoadState(LoadState.NETWORKIDLE);
        	System.out.println("6");
    	reqp.click(tab_active);
    		System.out.println("7");
        reqp.fill(field_search, prop.getProperty("ORGANIZATION_NAME"));
    		System.out.println("8");
    	reqp.innerText(acptOrgName);
    	Assert.assertTrue(acptOrgName, true);
    	System.out.println(reqp.innerText(acptOrgName)); 	
    }
    
    
    
    public void rejectOrg() {
    	reqp.click(tab_req);
			System.out.println("1");
		reqp.waitForLoadState(LoadState.NETWORKIDLE);
		reqp.fill(field_search, prop.getProperty("REJECT_ORGANIZATION"));
			System.out.println("2");
		reqp.click(org);
			System.out.println("3");
		reqp.waitForLoadState(LoadState.NETWORKIDLE);
		reqp.click(btn_reject);
			System.out.println("4");
		reqp.click(btn_yes);
	    reqp.waitForLoadState(LoadState.NETWORKIDLE);
	    		System.out.println("5");
		reqp.fill(field_reason, prop.getProperty("REJECT_REASON"));
			System.out.println("6");
		reqp.click(btn_submit);
		reqp.waitForLoadState(LoadState.NETWORKIDLE);
			System.out.println("7");
		reqp.click(btn_ok);
		reqp.waitForLoadState(LoadState.NETWORKIDLE);
    		System.out.println("8");
    	reqp.click(tab_reject);
    	reqp.fill(field_search, prop.getProperty("REJECT_ORGANIZATION"));
			System.out.println("9");
		reqp.innerText(acptOrgName);
		Assert.assertTrue(acptOrgName, true);
			System.out.println(reqp.innerText(acptOrgName)); 	
    	
    }
    
    
    public void backToReq() {
    	reqp.click(tab_req);
    	System.out.println("1");
    		reqp.waitForLoadState(LoadState.NETWORKIDLE);
    	reqp.fill(field_search, prop.getProperty("ORGANIZATION_NAME"));
    	System.out.println("2");
    	reqp.click(org);
    	System.out.println("3");
    		reqp.waitForLoadState(LoadState.NETWORKIDLE);
    	reqp.click(btn_back);
    	System.out.println("4");
    }
    
    	
    
    public void approveRejectedOrg() {
    	reqp.click(tab_reject);
    		System.out.println("1");
    	reqp.waitForLoadState(LoadState.NETWORKIDLE);
    	reqp.fill(field_search, prop.getProperty("REJECT_ORGANIZATION"));
    		System.out.println("2");
    	reqp.click(org);
    		System.out.println("3");
    	reqp.waitForLoadState(LoadState.NETWORKIDLE);
    	reqp.click(btn_approve);
    		System.out.println("4");
    	reqp.click(btn_yes);
    	reqp.waitForLoadState(LoadState.NETWORKIDLE);
    		System.out.println("5");
    	reqp.click(btn_ok);
        reqp.waitForLoadState(LoadState.NETWORKIDLE);
        	System.out.println("6");
        	reqp.click(tab_active);
    		System.out.println("7");
        reqp.fill(field_search, prop.getProperty("REJECT_ORGANIZATION"));
    		System.out.println("8");
    	reqp.innerText(acptOrgName);
    	Assert.assertTrue(acptOrgName, true);
    	System.out.println(reqp.innerText(acptOrgName)); 	
    }
	
	

}
