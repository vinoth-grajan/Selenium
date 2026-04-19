package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import BaseClass.BaseClass;

public class LoginPage extends BaseClass {

	private final By userName = By.id("username");
	private final By passWord = By.id("password");
	private final By loginButton = By.id("submit");

	private WebDriver driver;
	private BaseClass baseClass;

	public LoginPage(BaseClass baseClass, WebDriver driver) {
		this.baseClass = baseClass;
		this.driver = driver;
	}

	public void setUserName(String username) {
		baseClass.setValue(userName, username);
	}

	public void setPassword(String password) {
		baseClass.setValue(passWord, password);
	}

	public void clickLoginButton() {
		baseClass.click(loginButton);
	}

	public String getHomePageTitle() {
		return driver.getTitle();
	}
}
