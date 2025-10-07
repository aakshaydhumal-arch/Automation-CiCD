package rahulshettyacademy.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckOutPage extends  AbstractComponent {
	
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver)
	{
		super(driver);
		this.driver =driver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	
	@FindBy(css=".action__submit")
	WebElement submitt;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement country;
	
	
	@FindBy(xpath="//button[contains(@class,'ta-item')][2]")
	WebElement SelectCountry;
	
	@FindBy(css=".totalRow button")
	WebElement checkout;
	
	By result = By.cssSelector(".ta-results");
	
	
	
	public void checkOut()
	{
		checkout.click();
	}
		
	public void selectCoutry(String countryName)
	{
		
		Actions a= new Actions(driver);
		a.sendKeys(country,countryName).build().perform();
		waitForElementToAppear(result);
		SelectCountry.click();

	}
	
	 public confirmationPage submitOrder()
	{
		
		WebElement element = waitForElementTosappear(submitt);


		try {
		    // Try normal Selenium click
		    element.click();
		} catch (ElementClickInterceptedException e) {
		    // If intercepted, scroll & click via JS
		    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
		
		return new confirmationPage(driver);
	}

	
	

}
