package rahulshettyacademy.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {

	WebDriver driver ;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
	}
	
	//WebElement useremail=driver.findElement(By.id("userEmail")).sendKeys("aakshay.dhumal@gmail.com");
	//driver.findElement(By.id("userPassword")).sendKeys("akshay7447@");
	//driver.findElement(By.id("login")).click();
	//pageFactory
	
	@FindBy(id="userEmail")
	WebElement useremail;
	
	@FindBy(id="userPassword")
	WebElement userPassword;
	
	@FindBy(id="login")
	WebElement login;
	
	//document.querySelector(".ng-tns-c4-101.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error")
	
	@FindBy(css="[class*='flyInOut']")
	
	WebElement loginError;
	
	public ProductCatalogue loginAlppication(String email, String passWord)
	{
		useremail.sendKeys(email);
		userPassword.sendKeys(passWord);
		login.click();
		ProductCatalogue productcatalogue = new ProductCatalogue(driver);
		
		return productcatalogue;
		
	}
	
	public String getErrorMessage()
	{
		
		waitForElementTosappear(loginError);
		return loginError.getText();	
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().window().maximize();
	}
	
}
