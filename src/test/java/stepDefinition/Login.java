package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class Login  {
    WebDriver driver;
    String url ="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    @Given("User has launched the browser and the application")
    public void launchApp() {
        driver = new ChromeDriver();
        driver.get(url);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @When("user enters valid username")
    public void enterValidUsername() {
        driver.findElement(By.name("username")).sendKeys("Admin");
    }
    @When("user enters valid password")
    public void enterValidPwd() {
        driver.findElement(By.name("password")).sendKeys("admin123");
    }
    @When("user clicks login button")
    public void clickLoginBtn() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
    @Then("User must be in homepage")
    public void user_must_be_in_homepage() {
        Assert.assertEquals("OrangeHRM",driver.getTitle());
        driver.close();
    }
}
