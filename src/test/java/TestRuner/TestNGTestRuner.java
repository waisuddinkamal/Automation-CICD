package TestRuner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(
	    features = "src/test/java/FeatureFiles",
	    glue = "StepDefinitions",
	    monochrome = true,
	    tags = "@Smoke",
	    plugin = {"html:target/cucumber.html"}
	)
	
public class TestNGTestRuner extends AbstractTestNGCucumberTests{

}
