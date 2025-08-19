package saas.pages;


import java.util.Properties;

import com.microsoft.playwright.Page;

import saas.base.BaseTest;

public class LLMMappingPage extends BaseTest {
	private Page mapp;
    private Properties prop;
	
	  // Locators
	private String dash = "//div[@class='Sidebar_navLinks__wuuTP Sidebar_navLinksmob__Bw7fU']//div[2]";
	private String btn_addMod = "//button[@id='create_model']";
	private String yesBtn = "//button[normalize-space()='Yes']";
//    private String noBtn = "//button[@class='swal2-cancel swal2-styled']";
    private String okBtn = "//button[normalize-space()='OK']";
	private String drop_proj = "//select[@name='selectedOption']";
	private String costLimit ="//span[normalize-space()='Project Cost Limit:']";
	private String field_costLimit = "//input[@placeholder='>= 0']";
	private String drop_model = "//select[@name='selectedModel']";
	private String btn_generate = "//button[normalize-space()='Generate']";
	private String btn_add = "//button[normalize-space()='Add']";
	private String inputcost = "//input[@name='inputTokens']";
	private String outputCost = "//input[@name='outputTokens']";
	private String btn_subscribe = "//button[normalize-space()='Subscribe Model']";
	private String field_search = "//input[@class='ModelsPage_search_bar__wIh9q form-control']";
	private String alert = "//div[@role='dialog']";
	
	   // Constructor 
    public LLMMappingPage(Page mapp, Properties prop) {
        this.mapp = mapp;
        this.prop = prop;
    }
	
	
	
	// Methods
    public void AddProjectWithModel() {
    	mapp.click(dash);
    	System.out.println("dash");
    	mapp.click(btn_addMod);
    	System.out.println("1");
    	mapp.click(yesBtn);
    	System.out.println("2");
    	selectRandomOption(mapp, drop_proj);
    	System.out.println("3");
    	String cost = mapp.innerText(costLimit);
    	System.out.println("4 - " + cost);
    	mapp.fill(field_costLimit, "20");
    	System.out.println("5");
    	selectRandomOption(mapp, drop_model);
    	System.out.println("6");
    	String input = mapp.innerText(inputcost);
    	String output = mapp.innerText(outputCost);
    	System.out.println("Input Cost: " + input);
    	System.out.println("Output  Cost: " + output);
    	mapp.click(btn_generate);
    	System.out.println("7");
    	mapp.click(btn_add);
    	System.out.println("8");
    	mapp.click(yesBtn);
    	System.out.println("9");
    	mapp.click(okBtn);
    	System.out.println("10");
    	
    }

    
    public void AddModel() {
    	mapp.click(dash);
//    	mapp.waitForLoadState(LoadState.NETWORKIDLE);
    	System.out.println("dash");
//    	mapp.waitForLoadState(LoadState.NETWORKIDLE);
    	mapp.waitForSelector(field_search);
    	mapp.click(field_search);
    	System.out.println("clicked");
    	mapp.fill(field_search, prop.getProperty("PROJECT_NAME"));
    	System.out.println("proj");
    	mapp.click(btn_subscribe);
    	System.out.println("1");
    	mapp.click(yesBtn);
    	System.out.println("2");
    	String cost = mapp.innerText(costLimit);
    	System.out.println("3 - " + cost);
    	mapp.fill(field_costLimit, "1");
    	System.out.println("4");
    	selectRandomOption(mapp, drop_model);
    	System.out.println("5");
    	if(mapp.isVisible(alert)) {
    		mapp.click(okBtn);
    		selectRandomOption(mapp, drop_model);
    		String input = mapp.innerText(inputcost);
        	String output = mapp.innerText(outputCost);
        	System.out.println("Input Cost: " + input);
        	System.out.println("Output  Cost: " + output);
        	mapp.click(btn_add);
        	System.out.println("6");
        	mapp.click(yesBtn);
        	System.out.println("7");
        	mapp.click(okBtn);
        	System.out.println("8");
    	}else {
    	String input = mapp.innerText(inputcost);
    	String output = mapp.innerText(outputCost);
    	System.out.println("Input Cost: " + input);
    	System.out.println("Output  Cost: " + output);
    	mapp.click(btn_add);
    	System.out.println("6");
    	mapp.click(yesBtn);
    	System.out.println("7");
    	mapp.click(okBtn);
    	System.out.println("8");
    	}
    }
    
    
    
    
}
