package saas.pages;

import java.util.Properties;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

import saas.base.BaseTest;

public class AddProjectsUserPage extends BaseTest {
    private Page projp;
    private Properties prop;
    
//    Locators Project
//    private String tab_proj = "//button[normalize-space()='Projects']";
    private String btn_addProj = "//button[normalize-space()='Add Project']";
    private String field_projName = "//input[@id='projectName']";
//    private String drop_orgName = "//select[@id='organizationSelect']";
    private String field_costLimit = "//input[@id='costLimit']";
//    private String btn_cancel = "//button[normalize-space()='Cancel']";
    private String btn_add = "//button[normalize-space()='Add']";
    private String btn_yes = "//button[normalize-space()='Yes']";
//    private String btn_no = "//button[@class='swal2-cancel swal2-styled']";
    private String field_searchProj = "//input[@placeholder='Search projects...']";
    private String projName = "(//div[@id='cell-1-undefined'])[1]";
    private String btn_ok = "//button[normalize-space()='OK']";
//    Users
    private String tab_user = "//button[normalize-space()='Users']";
    private String btn_addUser = "//button[normalize-space()='Add User']";
    private String field_Uname = "//input[@placeholder='User Name']";
    private String field_Uemail = "//input[@placeholder='Email ID']";
    private String drop_Utype = "//select[@name='userType']";
    private String drop_Ustatus = "//select[@name='status']";
//    (//option[@value='1'])[1]
    private String check = "//input[starts-with(@id,'project-')]";
    private String field_Usearch = "//input[@placeholder='Search users...']";
    private String userName = "(//div[@id='cell-1-undefined'])[1]";

    
	
    public AddProjectsUserPage(Page projp, Properties prop) {
        this.projp = projp;
        this.prop = prop;
    }
    
    
    
    public void AddProject() {
    	projp.click(btn_addProj);
    	System.out.println("1");
    	projp.fill(field_projName, prop.getProperty("PROJECT_NAME"));
    	System.out.println("2");	
    	projp.fill(field_costLimit, prop.getProperty("COST_LIMIT"));
    	System.out.println("3");
    	projp.click(btn_add);
    	System.out.println("4");
    	projp.click(btn_yes);
    	System.out.println("5");
    	projp.click(btn_ok);
    	System.out.println("6");
    	projp.fill(field_searchProj, prop.getProperty("PROJECT_NAME"));
    	System.out.println("7");
    	String pro = projp.innerText(projName);
    	System.out.println(pro);   	
    }
    
    
    
    
    
    public void AddUser() {
    	projp.click(tab_user);
    	projp.click(btn_addUser);
//    	projp.waitForLoadState(LoadState.NETWORKIDLE);
    	System.out.println("1");
    	projp.fill(field_Uname, prop.getProperty("USER_NAME"));
    	System.out.println("2");	
    	projp.fill(field_Uemail, prop.getProperty("USER_EMAIL"));
    	System.out.println("3");
    	selectRandomOption(projp,drop_Utype);
    	System.out.println("4");
    	projp.selectOption(drop_Ustatus, "1");
    	System.out.println("5");
    	projp.fill(field_searchProj, prop.getProperty("PROJECT_NAME"));
    	System.out.println("6");
    	projp.click(check);
    	System.out.println("7");
    	projp.click(btn_add);
    	System.out.println("8");
    	projp.click(btn_yes);
    	System.out.println("9");
    	projp.click(btn_ok);
    	System.out.println("10");
    	projp.waitForLoadState(LoadState.NETWORKIDLE);
    	projp.reload();
    	projp.fill(field_Usearch, prop.getProperty("USER_NAME"));
    	System.out.println("user");
    	String user = projp.innerText(userName);
    	System.out.println(user);   	
    }

    
    
}
