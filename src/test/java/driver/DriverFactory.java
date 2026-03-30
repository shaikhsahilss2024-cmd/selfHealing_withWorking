package driver;

import com.epam.healenium.SelfHealingDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private static final ThreadLocal<SelfHealingDriver> driverHolder = new ThreadLocal<>();

    public static SelfHealingDriver getDriver() {
        if (driverHolder.get() == null) {  // avoid re-initializing if already set
            // Step 1: Setup chromedriver via WDM
            // Remove WebDriverManager lines entirely, replace with:
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\0043T7744\\Downloads\\SelfHealingusingHealenium-main\\SelfHealingusingHealenium-main\\src\\test\\java\\driver\\chromedriver.exe");

            // Step 2: Configure Chrome
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--no-sandbox");

            // Step 3: Create plain ChromeDriver
            ChromeDriver chromeDriver = new ChromeDriver(options);

            // Step 4: Wrap with Healenium
            SelfHealingDriver healingDriver = SelfHealingDriver.create(chromeDriver);
            driverHolder.set(healingDriver);
        }
        return driverHolder.get();
    }

    public static void quitDriver() {
        if (driverHolder.get() != null) {
            driverHolder.get().quit();
            driverHolder.remove();
        }
    }
}