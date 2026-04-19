package StepDefinitions;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import BaseClass.BaseClass;
import PageObject.LoginPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPageStepDef extends BaseClass {

	BaseClass baseClass = new BaseClass();
	WebDriver driver = BaseClass.getDriver();
	LoginPage loginPage = new LoginPage(baseClass, driver);

	@Given("I am on the login page")
	public void i_am_on_the_login_page() {
		// Write code here that turns the phrase above into concrete actions
		launchApplication();
	}

	@When("I enter valid <username> and <password>")
	public void i_enter_valid_username_and_password(DataTable dataTable) {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
		// Map<K, List<V>>. E,K,V must be a String, Integer, Float,
		// Double, Byte, Short, Long, BigInteger or BigDecimal.
		//
		// For other transformations you can register a DataTableType.
		List<Map<String, String>> credentials = dataTable.asMaps(String.class, String.class);

		for (Map<String, String> row : credentials) {
			String username = row.get("username");
			String password = row.get("password");
			loginPage.setUserName(username);
			loginPage.setPassword(password);
			loginPage.clickLoginButton();

		}
	}

	@Then("I verify homepage is appearing after successful login")
	public void i_verify_homepage_is_appearing_after_successful_login() {
		// Write code here that turns the phrase above into concrete actions
		String pageTitle = loginPage.getHomePageTitle();
		Assert.assertTrue(pageTitle.contains("Logged In Successfully"), "Login Successfull");

	}
}
