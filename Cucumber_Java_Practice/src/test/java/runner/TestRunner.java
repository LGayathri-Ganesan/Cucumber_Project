package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"C:\\Users\\gayul\\IdeaProjects\\Cucumber_Java_Automation\\Cucumber_Java_Practice\\src\\test\\resources\\Login.feature"},
        glue = {"stepDefinition"},
        plugin = {"pretty", "html:target/cucumber-reports"},
        monochrome = true,
        dryRun=false,
        publish = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
