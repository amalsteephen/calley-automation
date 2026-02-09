package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    By email = By.id("txtEmail");
    By password = By.id("txtPassword");
    By loginBtn = By.id("btnLogin");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean login(String user, String pass) {

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(email));

            driver.findElement(email).sendKeys(user);
            driver.findElement(password).sendKeys(pass);
            driver.findElement(loginBtn).click();

            return true;

        } catch (TimeoutException e) {
            System.out.println(
                "Login page not accessible due to CAPTCHA / SSO / UI change"
            );
            return false;
        }
    }
}
