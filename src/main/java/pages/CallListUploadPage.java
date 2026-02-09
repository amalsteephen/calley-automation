package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CallListUploadPage {

    WebDriver driver;
    WebDriverWait wait;

    public CallListUploadPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By callListMenu = By.linkText("Call List");
    By powerImport = By.linkText("Power Import");
    By listName = By.id("txtListName");
    By uploadCsv = By.id("fileUpload");
    By importBtn = By.id("btnImport");

    public boolean uploadCsv(String list, String csvPath) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(callListMenu)).click();
            wait.until(ExpectedConditions.elementToBeClickable(powerImport)).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(listName))
                .sendKeys(list);

            driver.findElement(uploadCsv).sendKeys(csvPath);

            driver.findElement(importBtn).click();
            return true;
        } catch (Exception e) {
            System.out.println("CSV upload blocked due to login/CAPTCHA");
            return false;
        }
    }
}
