package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.RegistrationPage;

public class RegistrationTest extends BaseClass {

    @Test
    public void verifyRegistration() {

        driver.get(prop.getProperty("url"));

        RegistrationPage rp = new RegistrationPage(driver);
        rp.registerUser(
                prop.getProperty("name"),
                prop.getProperty("email"),
                prop.getProperty("password")
        );
    }
}
