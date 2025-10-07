package rahulshettyacademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageObjects.LandingPage;

public class BaseTest {

	public WebDriver driver;

	public LandingPage landingPage;

	public WebDriver initializeDriver() throws IOException {

		// properties class

		Properties prod = new Properties();

		// FileInputStream fis = new FileInputStream(
		// "C:\\Users\\akshay.dhumal\\eclipse-workspace\\SeleniumFrameworkDesign\\src\\main\\java\\rahulshettyacademy\\resources\\Global.properties");

		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "//src//main//java//rahulshettyacademy//resources//Global.properties");

		prod.load(fis);

		String browserName = System.getProperty("browser") != null ? System.getProperty("browser")
				: prod.getProperty("browser");

		if (browserName.contains("chrome")) {
			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			if (browserName.contains("headless")) {
				options.addArguments("--headless=new"); // Headless mode
				options.addArguments("--disable-gpu"); // Disable GPU
				options.addArguments("--no-sandbox"); // Needed in Jenkins/Docker
				options.addArguments("--disable-dev-shm-usage"); // Prevents /dev/shm errors
				options.addArguments("--window-size=1440,900"); // Virtual window size
			}
			driver = new ChromeDriver(options);
			// driver.manage().window().setSize(new Dimension(1440,900));// helps to run in
			// fullscreen

			if (!browserName.contains("headless")) {
				driver.manage().window().setSize(new Dimension(1440, 900));
			}

		} else if (browserName.equalsIgnoreCase("firefox")) {
			WebDriverManager.chromedriver().setup();
			driver = new FirefoxDriver();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		return driver;

	}

	public List<HashMap<String, String>> getJsonDataToMap(String filepath) throws IOException {
		// read json to string
		String jsonContent = FileUtils.readFileToString(new File(filepath), StandardCharsets.UTF_8);

		// String to HashMap- Jackson Datbind

		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		return data;

		// {map, map}

	}

	public String getScreenShot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;

		File source = ts.getScreenshotAs(OutputType.FILE);
		// File file = new
		// File("C:\\Users\\akshay.dhumal\\eclipse-workspace\\SeleniumFrameworkDesign" +
		// testCaseName +".png");
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		// return
		// ("C:\\Users\\akshay.dhumal\\eclipse-workspace\\SeleniumFrameworkDesign" +
		// testCaseName +".png");
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";

	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchAplication() throws IOException {
		driver = initializeDriver();
		landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.close();

	}

}
