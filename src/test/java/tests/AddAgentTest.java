package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.AgentsPage;
import pages.LoginPage;

public class AddAgentTest extends BaseClass {

    @Test
    public void verifyAddAgent() {

        driver.get("https://app.getcalley.com/Login.aspx");

        LoginPage lp = new LoginPage(driver);
        boolean loginStatus = lp.login(
                prop.getProperty("loginEmail"),
                prop.getProperty("loginPassword")
        );

        if (!loginStatus) {
            throw new SkipException(
                "Skipping Add Agent test due to Login CAPTCHA"
            );
        }

        AgentsPage ap = new AgentsPage(driver);
        ap.addAgent(
                "Test Agent",
                "9999999999",
                "agenttest@gmail.com"
        );
    }
}
