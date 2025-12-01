package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import utils.configReader;

public class BaseClass {
    public static WebDriver driver;

    public static void setup() {
        configReader.loadConfig();

        String browser = configReader.get("browser");

        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--disable-notifications");

            driver = new ChromeDriver(options);   // ONLY headless driver
        }

        driver.manage().window().maximize();
        driver.get(configReader.get("url"));
    }

    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
