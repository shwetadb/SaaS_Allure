package saas.tests;

import java.io.IOException;
import org.testng.annotations.*;

import saas.base.BaseTest;
import saas.pages.RegistrationPage;

public class SaaS01_RegistrationTest extends BaseTest {

    public RegistrationPage regist;

    @BeforeMethod
    public void excutebefore() throws IOException {
        // Use the inherited 'page' and 'properties' from BaseTest
        regist = new RegistrationPage(page, properties);
    }

    @Test(priority = 0, description = "Checking the Registration by selecting random country, state, city")
    public void checkRandomRegistrationFlow() {
        regist.validRegist();
    }
    
    
    @Test(priority = 1, description = "Checking the Registration to Reject")
    public void checkRegistrationtoReject() {
        regist.registToReject();
    }
}
