package saas.pages;

import java.util.Properties;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Locator.IsVisibleOptions;
import com.microsoft.playwright.Page;

import saas.base.BaseTest;

public class AddCredits extends BaseTest {
	private Page creditP ;
    private Properties prop;

    private String about = "//body/div[@class='sc-dDvxFM gFxdPs']/div[@class='MainLayout_subLayoutMainConatiner__1g0cA container-fluid']/div[@class='p-0 MainLayout_leftPartWrapper__IQfLv']/div[@class='sc-gTrWKq itUkBg']/div[contains(@class,'Sidebar_sidebar__86IlD Sidebar_sidebarmob__u8tTB')]/div/div[1]/div[1]/img[1]";
    private String creditTab = "//button[@id='organization-tabs-tab-billing']";
    private String transTab = "//button[@id='organization-tabs-tab-paymenthistory']";
    private String creditBtn = "//button[normalize-space()='Add to credit balance']";
    private String amountField = "//input[@id='creditAmount']";
    private String addBtn = "//button[normalize-space()='Add Credit']";
    private String dialogAmount = "//div[@class='modal-content']";
    private final String stripamt = "//*[@class=\"CurrencyAmount\"]";
    
    
    public AddCredits(Page creditP, Properties prop) {
        this.creditP = creditP;
        this.prop = prop;
    }
    
    
    public void navToAddCreditTab() {
    	creditP.click(about);
    	creditP.click(creditTab);
    }
    
    
    Locator dialogAmountLocator = page.locator(dialogAmount);
    
    
    public void clickAddCreditBtn() {
    	navToAddCreditTab();
    	creditP.click(creditBtn);
    	if (dialogAmountLocator.isVisible()) {
            System.out.println("Dialog is visible after clicking Add Credit button.");

            creditP.fill(amountField, "1");
            creditP.click(addBtn);
            
    		page.waitForURL("https://checkout.stripe.com/**");
        	String strpamt = page.textContent(stripamt);
        	System.out.println("strpamt" + strpamt);
    		if (page.url().contains("checkout.stripe.com")) {
                System.out.println("Successfully navigated to Stripe Checkout Page!");
            } else {
                System.out.println("Failed to reach Stripe page. Current URL: " + page.url());
            }
        } else {
            System.out.println("Dialog is NOT visible.");
        }
    }
}
