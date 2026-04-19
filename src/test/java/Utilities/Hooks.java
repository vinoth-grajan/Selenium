package Utilities;

import java.io.ByteArrayInputStream;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import BaseClass.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

public class Hooks {

	private WebDriver driver;

	@Before
	public void setUp(Scenario scenario) {
		System.out.println(">>> Starting Scenario: " + scenario.getName());
		driver = BaseClass.getDriver(); // custom driver manager
		driver.manage().window().maximize();
	}

	@After
	public void tearDown(Scenario scenario) {
		if (scenario.isFailed()) {
			// Capture screenshot on failure
			byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			Allure.addAttachment("Failed Screenshot", new ByteArrayInputStream(screenshot));
		}

		System.out.println(">>> Ending Scenario: " + scenario.getName());
		BaseClass.quitDriver();
	}
}
