package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/cucumber", glue = "Amey_u.Selemium_frameworkdesign.stepDefinitions", monochrome = true,tags="@Regression" ,plugin = {
		"html:target/cucumber.html" })
public class TestNGRTestRunner extends AbstractTestNGCucumberTests{

}
