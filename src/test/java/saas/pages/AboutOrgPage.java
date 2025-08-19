package saas.pages;

import java.util.Properties;

import com.microsoft.playwright.Page;

import saas.base.BaseTest;

public class AboutOrgPage extends BaseTest {
    private Page aboutP;
    private Properties prop;
	
    private String about = "//body/div[@class='sc-dDvxFM gFxdPs']/div[@class='MainLayout_subLayoutMainConatiner__1g0cA container-fluid']/div[@class='p-0 MainLayout_leftPartWrapper__IQfLv']/div[@class='sc-gTrWKq itUkBg']/div[contains(@class,'Sidebar_sidebar__86IlD Sidebar_sidebarmob__u8tTB')]/div/div[1]/div[1]/img[1]";
    private String aboutTab = "//button[@id='organization-tabs-tab-about']";
	private String edit = "//button[normalize-space()='Edit']";
	private String save = "//button[normalize-space()='Save']";
	private String cancel = "//button[normalize-space()='Cancel']";
	private String orgName = "//input[@placeholder='Enter Organization Name']";
	private String email = "//input[@placeholder='Enter Email Address']";
	private String phNo = "//input[@placeholder='Enter 10-digit phone number']";
	private String country = "(//select[@class='About_inputStyle__5kj6Z'])[1]";
	private String address = "//textarea[@placeholder='Enter Organization Address']";
	private String state = "(//select[@class='About_inputStyle__5kj6Z'])[2]";
	private String city = "(//select[@class='About_inputStyle__5kj6Z'])[3]";
	private String pinCode = "//input[@placeholder='Enter Postal Code']";
	private String logo = "//input[@type='file']";
	private String cost = "//input[@placeholder='Enter LLM Usage Cost']";
	private String projNo = "//input[@placeholder='Number of Projects']";
	private String adminNo = "//input[@placeholder='Number of Admins']";
	private String userNo = "//input[@placeholder='Number of Users']";
	
	
    public AboutOrgPage(Page aboutP, Properties prop) {
        this.aboutP = aboutP;
        this.prop = prop;
    }
}
