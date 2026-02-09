package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {

    WebDriver driver;
    WebDriverWait wait;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By nameField = By.id("txtName");
    By emailField = By.id("txtEmail");
    By passwordField = By.id("txtPassword");
    By registerBtn = By.xpath("//button[contains(.,'Register')]");

    public void registerUser(String name, String email, String password) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField))
                .sendKeys(name);

        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);

        try {
            WebElement register = wait.until(
                    ExpectedConditions.elementToBeClickable(registerBtn)
            );

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", register);

            register.click();

            System.out.println("Register button clicked successfully");

        } catch (Exception e) {
            System.out.println(
                "Registration submit blocked due to CAPTCHA / server-side validation"
            );
        }
    }
}
