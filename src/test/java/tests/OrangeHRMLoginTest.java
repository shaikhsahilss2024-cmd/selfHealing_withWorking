package tests;

import com.epam.healenium.SelfHealingDriver;
import driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class MyntraLoginTest {

    @Test
    public void testHealingLocators_Myntra_XPath() throws InterruptedException {
        SelfHealingDriver driver = DriverFactory.getDriver();
        System.out.println("Driver class: " + driver.getClass().getName());

        // Navigate to Myntra login
        driver.get("https://www.myntra.com/login?referer=https%3A%2F%2Fwww.myntra.com%2F");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Wait for mobile/email input using XPath
        By emailMobileField = By.xpath("//input[@type='text' and @placeholder[contains(., 'Mobile')]]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailMobileField));
        Thread.sleep(2000);

        // Break the locator using JS to simulate UI change
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "document.evaluate(\"//input[@type='text' and contains(@placeholder,'Mobile')]\"," +
                        " document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null)" +
                        ".singleNodeValue.setAttribute('placeholder','broken');"
        );

        Thread.sleep(2000); // give Healenium time to notice

        // Healenium should heal and find the correct field
        driver.findElement(emailMobileField).sendKeys("your-email-or-mobile");

        // Password field XPath
        By passwordField = By.xpath("//input[@type='password' and @placeholder[contains(., 'Password')]]");
        driver.findElement(passwordField).sendKeys("your-password");

        // Login button XPath
        By loginBtn = By.xpath("//button[contains(text(),'LOGIN') or contains(text(),'Login')]");
        driver.findElement(loginBtn).click();

        // Wait for a post-login element (e.g., user icon or URL change)
        wait.until(ExpectedConditions.urlContains("myntra.com"));

        System.out.println("Login attempted! Current URL: " + driver.getCurrentUrl());
    }

    @AfterMethod
    public void tearDown() {
        // DriverFactory.quitDriver(); // Uncomment to close driver
    }
}