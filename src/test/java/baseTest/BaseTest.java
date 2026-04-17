package baseTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

	public static WebDriver driver;
	public static Properties properties;

	public Properties loadProperty() throws IOException {
		FileInputStream fileInputStream = new FileInputStream("src\\main\\resources\\config.properties");
		properties = new Properties();
		properties.load(fileInputStream);
		return properties;
	}

	@BeforeSuite
	public void setUp() throws IOException {
		loadProperty();

		if (properties.getProperty("browser").equalsIgnoreCase("chrome")) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(properties.getProperty("url"));

		} else {
			System.out.println("Invalid browser...");
		}

	}

	@AfterSuite
	public void tearDown() {

		if (driver != null) {
			driver.quit();

		}
	}

}
