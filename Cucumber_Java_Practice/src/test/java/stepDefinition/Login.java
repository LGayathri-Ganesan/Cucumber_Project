package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.time.Duration;

public class Login {
    WebDriver driver = Hooks.driver;
    String url = "https://the-internet.herokuapp.com/login";

    @Given("user is in the login page")
    public void launchApp() {
        driver.get(url);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    //valid login credentials
    @When("user enters valid username and valid password")
    public void validLoginCred() {
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
    }
    //Invalid login credentials
    @When("user enters invalid username and invalid password")
    public void invalidLoginCred() {
        driver.findElement(By.name("username")).sendKeys("Abc");
        driver.findElement(By.name("password")).sendKeys("Abc123");
    }
    @And("user clicks submit button")
    public void submitBtn() {
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
    @Then("user should go to the secure area page")
    public void secureAreaPage() {
        Assert.assertTrue(driver.findElement(By.cssSelector(".flash.success")).getText().contains("secure area"));
        Assert.assertTrue(driver.findElement(By.tagName("p")).getText().contains("Logged in"));
        driver.findElement(By.xpath("//a/i[contains(text(),'Logout')]")).click();
    }
    @Then("user should get error msg")
    public void error_msg() {
            Assert.assertTrue(driver.findElement(By.id("flash")).getText().contains("username is invalid"));
            driver.quit();
    }
}
