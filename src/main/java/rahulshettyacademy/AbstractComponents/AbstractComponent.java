package rahulshettyacademy.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.Orderpage;

public class AbstractComponent {
	
	WebDriver driver;
	public AbstractComponent(WebDriver driver) {
		
		this.driver=driver;
	}
	
	@FindBy(css="[routerlink*='myorders']")
	
	WebElement myorder;
	
	@FindBy(css="[routerlink*='cart']")
	
	WebElement cartHeader;
	

	public void waitForElementToAppear(By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public CartPage gotCartPage()

	{
		cartHeader.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;	
	}
	
	 public Orderpage gotOrderPage()

	{
		myorder.click();
		
		Orderpage orderpage	= new Orderpage(driver);
		
		return orderpage;
	}
	public void waitForElementToDisappear(WebElement ele)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	
	public WebElement waitForElementTosappear(WebElement ele)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		return wait.until(ExpectedConditions.visibilityOf(ele));
	}
	

}
