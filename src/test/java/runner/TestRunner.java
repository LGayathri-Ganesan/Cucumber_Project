package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"C:\\Users\\gayul\\IdeaProjects\\Cucumber_Java_Automation\\src\\test\\resources\\features\\login.feature"},
        glue = {"stepDefinition"},
        plugin = {"pretty", "html:target/cucumber-reports"},
        monochrome = true,
        dryRun=false,
        publish = true)

public class TestRunner extends AbstractTestNGCucumberTests {
}

