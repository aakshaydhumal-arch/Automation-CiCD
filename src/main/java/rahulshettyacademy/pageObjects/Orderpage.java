package rahulshettyacademy.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class Orderpage extends AbstractComponent {

	
	WebDriver driver;
	
	public Orderpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		
		super(driver);
		this.driver = driver;

		PageFactory.initElements(driver, this);
	}

	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> productNames;
	
	
	public boolean verifyOrderDisplay(String productName)
	{
		
		boolean match =productNames.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName));
		
		return match;
		
	}
	
	

}
