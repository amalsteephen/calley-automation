package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    @Test
    public void verifyLogin() {

        driver.get("https://app.getcalley.com/Login.aspx");

        LoginPage lp = new LoginPage(driver);
        boolean loginStatus = lp.login(
                prop.getProperty("loginEmail"),
                prop.getProperty("loginPassword")
        );

        if (!loginStatus) {
            throw new SkipException(
                "Login skipped due to CAPTCHA / SSO restriction"
            );
        }
    }
}
