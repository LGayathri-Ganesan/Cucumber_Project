package stepDefinition;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hooks {
    static WebDriver driver;

    @BeforeAll
    public static void openBrowser(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterAll
    public static void closeBrowser(){
        driver.quit();
    }
}
