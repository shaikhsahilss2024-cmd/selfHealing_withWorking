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

public class OrangeHRMLoginTest {

    @Test
    public void testHealingLocators() throws InterruptedException {
        SelfHealingDriver driver = DriverFactory.getDriver();
        System.out.println("Driver class: " + driver.getClass().getName());

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Thread.sleep(3000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "document.getElementsByName('username')[0].setAttribute('name','usernam');"
        );
        Thread.sleep(10000);  // 10 seconds
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

        // Broken locator — Healenium should heal usernam → username
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.urlContains("dashboard"));
        System.out.println("Login successful! URL: " + driver.getCurrentUrl());
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}