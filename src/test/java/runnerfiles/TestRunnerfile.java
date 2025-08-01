package runnerfiles;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {"C:\\Users\\DELL\\eclipse-testing\\Cucumberbddproject2\\allfeature\\login22.feature","C:\\Users\\DELL\\eclipse-testing\\Cucumberbddproject2\\allfeature\\support.feature"},
    glue = {"OrangeHRM22"},
    plugin = {"pretty", "html:target/cucumber-reports"},
    monochrome = true,
    dryRun = false,
    publish = true
)

public class TestRunnerfile extends AbstractTestNGCucumberTests{

}

