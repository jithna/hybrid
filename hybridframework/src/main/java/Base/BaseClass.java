package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utils.configReader;

public class BaseClass {
	 public static WebDriver driver;
	    public static void setup() {
	        configReader.loadConfig();
	        String browser = configReader.get("browser");
	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        }
	        driver.manage().window().maximize();
	        driver.get(configReader.get("url"));
	    }
	    public static void tearDown() {

	        driver.quit();

	    }
}

