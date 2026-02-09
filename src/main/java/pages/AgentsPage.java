package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AgentsPage {

    WebDriver driver;
    WebDriverWait wait;

    public AgentsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // Sidebar Agents menu (robust locator)
    By agentsMenu = By.xpath("//a[contains(.,'Agent')]");

    // Add Agent button
    By addAgentBtn = By.xpath("//button[contains(.,'Add')]");

    // Agent form fields
    By nameField = By.id("txtName");
    By phoneField = By.id("txtPhone");
    By emailField = By.id("txtEmail");

    public void addAgent(String name, String phone, String email) {

        // Ensure main page context
        driver.switchTo().defaultContent();

        // Click Agents menu using JS (sidebar safe)
        WebElement agents = wait.until(
                ExpectedConditions.visibilityOfElementLocated(agentsMenu)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", agents);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", agents);

        // Click Add Agent
        WebElement addBtn = wait.until(
                ExpectedConditions.elementToBeClickable(addAgentBtn)
        );
        addBtn.click();

        // Fill agent details
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField))
                .sendKeys(name);

        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(emailField).sendKeys(email);

        System.out.println("Agent form filled successfully");
    }
}
