package BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	private static WebDriver driver;
	private static String browser;
	private static String url;
	static Properties prop;
	static FileInputStream fis;

	public static WebDriver getDriver() {
		if (driver == null) {

			prop = new Properties();
			try {
				fis = new FileInputStream("src/main/resources/Util/browser.properties");
				prop.load(fis);

				browser = prop.getProperty("browser");

				System.out.println("Browser: " + browser);

				if (browser.equalsIgnoreCase("chrome")) {
					WebDriverManager.chromedriver().setup();
					driver = new ChromeDriver();
				} else if (browser.equalsIgnoreCase("edge")) {
					WebDriverManager.edgedriver().setup();
					driver = new EdgeDriver();
				} else {
					WebDriverManager.firefoxdriver().setup();
					driver = new FirefoxDriver();
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return driver;
	}

	public static void quitDriver() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}

	public static void launchApplication() {
		prop = new Properties();
		try {
			fis = new FileInputStream("src/main/resources/Util/browser.properties");
			prop.load(fis);
			url = prop.getProperty("url");
			System.out.println("Application: " + url);
			driver.get(url);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void setValue(By element, String value) {
		driver.findElement(element).sendKeys(value);
	}

	public void click(By element) {
		driver.findElement(element).click();
	}

	public void getText(By element) {
		driver.findElement(element).getText();
	}
}
