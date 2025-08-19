package saas.pages;

import java.util.Properties;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

import saas.base.BaseTest;
import saas.factory.BrowserFactory;

public class LoginPage extends BaseTest{
	
	private Page page;
    private final BrowserFactory browserFactory = new BrowserFactory();
    protected Properties properties = browserFactory.initializeConfigProperties();
    private String btn_login = "//button[normalize-space()='Log In']";
    private String email = "input[type='email']";
    private String pass = "input[type='password']";
    private String error= "//div[@class='text-danger mt-1']";
    private String quest1 = "//select[@id='securityQue1']";
    private String ans1 = "//input[@id='securityAns1']";
    private String quest2 = "//select[@id='securityQue2']";
//    private String ans2 = "//input[@id='securityAns2']";
    private String currPass = "//input[@id='currentPassword']";
    private String newPass = "//input[@id='newPassword']";
    private String confPass = "//input[@id='confirmNewPassword']";
    private String submit = "//button[normalize-space()='Submit']";
    private String yesBtn = "//button[normalize-space()='Yes']";
//    private String noBtn = "//button[@class='swal2-cancel swal2-styled']";
    private String okBtn = "//button[normalize-space()='OK']";
    
    
    

    public LoginPage(Page page) {
        this.page = page;
    }

    public void ValidSAUser() {
    	 page.waitForLoadState();
    	 page.fill(email, properties.getProperty("SUPER_ADMIN_EMAIL").trim());
    	 page.fill(pass, properties.getProperty("SUPER_ADMIN_PASSWORD").trim()); 
    	 page.click(btn_login);
    }
    
    public void InValidUser() {
   	 page.waitForLoadState();
   	 page.fill(email, "shweta@sstus.net");
   	 page.fill(pass, "hjasv@123");
        page.click(btn_login);
        if(error.isEmpty()) {
        	System.out.println("Empty");
        	
        }else {
//        	Assert.fail("User shwetap9118@gmail.com not found");
        	System.out.println(error);
        }
   }
    
    
    
    
    
    public void ValidAdminUser() {
   	 page.waitForLoadState();
   	 page.fill(email, properties.getProperty("ADMIN_EMAIL").trim());
//   	 System.out.println("1");
   	 page.fill(pass, properties.getProperty("ADMIN_CURRENT_PASSWORD").trim()); 
//   	System.out.println("2");
   	 page.click(btn_login);
//   	System.out.println("3");
   	 Locator securityQuestionDropdown = page.locator(quest1);
   	 if  (securityQuestionDropdown.isVisible()){
   		selectRandomOption(page, quest1);
   		page.fill(ans1, properties.getProperty("SEQURITY_ANSWER1").trim());
   		System.out.println("4");
   		selectRandomOption(page, quest2);
   		System.out.println("5");
   		page.fill(ans1, properties.getProperty("SEQURITY_ANSWER2").trim());
   		System.out.println("6");
   		page.fill(currPass, properties.getProperty("ADMIN_CURRENT_PASSWORD").trim());
   		System.out.println("7");
   		page.fill(newPass, properties.getProperty("ADMIN_PASSWORD").trim());
   		System.out.println("8");
   		page.fill(confPass, properties.getProperty("ADMIN_PASSWORD").trim());
   		System.out.println("9");
   		page.click(submit);
   		page.waitForLoadState(LoadState.NETWORKIDLE);
   		System.out.println("10");
   		page.click(yesBtn);
   		System.out.println("11");
   		page.click(okBtn);
   		System.out.println("Changed Password");
   			page.waitForLoadState(LoadState.NETWORKIDLE);
   		page.fill(email, properties.getProperty("ADMIN_EMAIL").trim());
   		System.out.println("12");
      	page.fill(pass, properties.getProperty("ADMIN_PASSWORD").trim()); 
      	System.out.println("13");
        page.click(btn_login);
        page.waitForLoadState(LoadState.NETWORKIDLE);
        System.out.println("logged In");
   	 	}else {
   	 		page.fill(pass, properties.getProperty("ADMIN_PASSWORD").trim()); 
   	 		page.click(btn_login);
   	 		System.out.println("logged in");
   	 	}
    }
    
    
    
    
    public void ValidUser() {
      	 page.waitForLoadState();
      	 page.fill(email, properties.getProperty("USER_EMAIL").trim());
//      	 System.out.println("1");
      	 page.fill(pass, properties.getProperty("USER_CURRENT_PASSWORD").trim()); 
//      	System.out.println("2");
      	 page.click(btn_login);
//      	System.out.println("3");
      	 Locator securityQuestionDropdown = page.locator("//div[@class='modal-content']");
      	 if  (securityQuestionDropdown.isVisible()){
      		selectRandomOption(page, quest1);
      		page.fill(ans1, properties.getProperty("USER_SEQURITY_ANSWER1").trim());
      		System.out.println("4");
      		selectRandomOption(page, quest2);
      		System.out.println("5");
      		page.fill(ans1, properties.getProperty("USER_SEQURITY_ANSWER2").trim());
      		System.out.println("6");
      		page.fill(currPass, properties.getProperty("USER_CURRENT_PASSWORD").trim());
      		System.out.println("7");
      		page.fill(newPass, properties.getProperty("USER_PASSWORD").trim());
      		System.out.println("8");
      		page.fill(confPass, properties.getProperty("USER_PASSWORD").trim());
      		System.out.println("9");
      		page.click(submit);
      		page.waitForLoadState(LoadState.NETWORKIDLE);
      		System.out.println("10");
      		page.click(yesBtn);
      		System.out.println("11");
      		page.click(okBtn);
      		System.out.println("Changed Password");
      			page.waitForLoadState(LoadState.NETWORKIDLE);
      		page.fill(email, properties.getProperty("USER_EMAIL").trim());
      		System.out.println("12");
         	page.fill(pass, properties.getProperty("USER_PASSWORD").trim()); 
         	System.out.println("13");
           page.click(btn_login);
           System.out.println("logged In");
      	 	}else {
      	 		page.fill(pass, properties.getProperty("USER_PASSWORD").trim()); 
      	 		page.click(btn_login);
      	 		System.out.println("logged in");
      	 	}
       }
    
	
	

}
