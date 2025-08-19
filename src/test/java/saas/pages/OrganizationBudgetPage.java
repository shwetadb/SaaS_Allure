package saas.pages;

import java.util.Properties;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

import saas.base.BaseTest;

public class OrganizationBudgetPage extends BaseTest {
	private Page budgetP ;
    private Properties prop;
    
    private String about = "//body/div[@class='sc-dDvxFM gFxdPs']/div[@class='MainLayout_subLayoutMainConatiner__1g0cA container-fluid']/div[@class='p-0 MainLayout_leftPartWrapper__IQfLv']/div[@class='sc-gTrWKq itUkBg']/div[contains(@class,'Sidebar_sidebar__86IlD Sidebar_sidebarmob__u8tTB')]/div/div[1]/div[1]/img[1]";
    private String budgetTab = "//button[@id='organization-tabs-tab-orgbudget']";
    private String addAlert = "//button[normalize-space()='Add alert']";
    private String orgBtn = "//input[@id='alertTypeOrganization']";
    private String modelBtn = "//input[@id='alertTypeModel']";
    private String projBtn = "//input[@id='alertTypeProject']";
    private String budgetPer = "//select[@id='usageExceeds']";
    private String emailSub = "//input[@id='subjectPrefix']";
    private String email = ".css-19bb58m";
    private String cancel = "//button[@type='button'][normalize-space()='Cancel']";
    private String setAlert = "//button[@type='button'][normalize-space()='Add alert']";
    
    
    public OrganizationBudgetPage(Page budgetP, Properties prop) {
        this.budgetP = budgetP;
        this.prop = prop;
    }
    
    
    public void addAlertOrg() {
    	budgetP.click(about);
//    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    	System.out.println("1");
    	budgetP.click(budgetTab);
//    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    	System.out.println("2");
    	budgetP.click(addAlert);
    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    	System.out.println("3");
    	budgetP.click(orgBtn);
    	System.out.println("4");
    	selectRandomOption(budgetP, budgetPer);
    	budgetP.fill(emailSub, "Org budget Percentage");
    	System.out.println("5");

    	budgetP.click(email);
    	
    	Locator options = budgetP.locator("div[id*='react-select'] div[class*='option']");
    	options.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    	options.filter(new Locator.FilterOptions().setHasText("shweta.paskanti@sstglobal.net")).first().click();

    	budgetP.click(setAlert);
    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    }
    
    
    public void addAlertModel() {
    	budgetP.click(about);
    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    	budgetP.click(budgetTab);
    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    	budgetP.click(addAlert);
    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    	budgetP.click(modelBtn);
    	selectRandomOption(budgetP, budgetPer);
    	budgetP.fill(emailSub, "Model budget Percentage");
    	budgetP.click(email);
    	
    	Locator options = budgetP.locator("div[id*='react-select'] div[class*='option']");
    	options.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    	options.filter(new Locator.FilterOptions().setHasText("shweta.paskanti@sstglobal.net")).first().click();

    	budgetP.click(setAlert);
    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    }
    
    
    public void addAlertProj() {
    	budgetP.click(about);
    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    	budgetP.click(budgetTab);
    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    	budgetP.click(addAlert);
    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    	budgetP.click(projBtn);
    	selectRandomOption(budgetP, budgetPer);
    	budgetP.fill(emailSub, "Model budget Percentage");
    	budgetP.click(email);
    	
    	Locator options = budgetP.locator("div[id*='react-select'] div[class*='option']");
    	options.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    	options.filter(new Locator.FilterOptions().setHasText("shweta.paskanti@sstglobal.net")).first().click();

    	budgetP.click(setAlert);
    	budgetP.waitForLoadState(LoadState.NETWORKIDLE);
    }
}
