package rahulshettyacademy.SeleniumFrameworkDesign;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeoutException;

import javax.lang.model.element.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageObjects.LandingPage;

public class StandAloneTestOriginal {

	public static void main(String[] args) throws TimeoutException {
		// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("userEmail")).sendKeys("aakshay.dhumal@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("akshay7447@");

		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
			List<WebElement> cartproducts = driver.findElements(By.cssSelector(".cartSection h3"));
			
			Boolean match =cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName));
			Assert.assertTrue(match);
			
			driver.findElement(By.cssSelector(".totalRow button")).click();
			
			Actions a= new Actions(driver);
			a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"India").build().perform();
			wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".ta-results")));
			
			
			driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		
			
			//driver.findElement(By.cssSelector(".action__submit")).click();
			
			// Wait until clickable
			WebElement element = wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.cssSelector(".action__submit"))));


			try {
			    // Try normal Selenium click
			    element.click();
			} catch (ElementClickInterceptedException e) {
			    // If intercepted, scroll & click via JS
			    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
			    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
			}
			
			
			String text =driver.findElement(By.cssSelector(".hero-primary")).getText();
			
			Assert.assertTrue(text.equalsIgnoreCase("Thankyou for the order."));
			
			
			
	}

}
