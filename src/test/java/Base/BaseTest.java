package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.ConfigReader;

public class BaseTest {

    protected WebDriver driver;
    @BeforeMethod
    public void setup() {

        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("app.url");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }

        if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        else if(browser.equalsIgnoreCase(null)){
        	System.out.println("browser does not exist");
        }
        // Extend for Firefox, Edge, etc.
        driver.manage().window().maximize();
        driver.get(url);
    }

	@AfterMethod
	public void teardown() {
		driver.quit();
	}

}
