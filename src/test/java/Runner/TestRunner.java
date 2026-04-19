package Runner;

import org.junit.runner.RunWith;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/Feature/Login.feature", glue = { "StepDefinitions",
		"Hooks" }, plugin = { "pretty",
				"html:target/cucumber-reports.html" }, tags = "@smoke", monochrome = true, dryRun = true)
public class TestRunner extends AbstractTestNGCucumberTests {

	// DataProvider ensures parallel execution of scenarios if needed
	@Override
	@DataProvider(parallel = true)
	public Object[][] scenarios() {
		return super.scenarios();
	}

	// Example of using TestNG @Test annotation to wrap execution
	@Test(description = "Run Cucumber scenarios with TestNG")
	public void runCucumberTests() {
		// This method will trigger the scenarios provided by DataProvider
		// Execution is managed by AbstractTestNGCucumberTests
	}
}
