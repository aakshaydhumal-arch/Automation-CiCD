package rahulshettyacademy.SeleniumFrameworkDesign;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.CheckOutPage;
import rahulshettyacademy.pageObjects.Orderpage;
import rahulshettyacademy.pageObjects.ProductCatalogue;
import rahulshettyacademy.pageObjects.confirmationPage;

public class SubmitOrderTest extends BaseTest {

	String testCaseName;
	String productName = "ZARA COAT 3";
	
	@Test(dataProvider="getData",groups={"purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException {
		// TODO Auto-generated method stub

		
		String countryName = "India";

		ProductCatalogue productcatalogue = landingPage.loginAlppication(input.get("email"), input.get("password"));

		List<WebElement> products = productcatalogue.getProdcutList();
		productcatalogue.addProductToCart(input.get("product"));
		CartPage cartpage = productcatalogue.gotCartPage();

		boolean match = cartpage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckOutPage CheckOutPage = cartpage.gotCheckout();

		CheckOutPage.selectCoutry(countryName);
		confirmationPage confirmationpage = CheckOutPage.submitOrder();
		String confirmationMessage = confirmationpage.getConfirmationMessage();
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("Thankyou for the order."));

	}

	
	@Test (dependsOnMethods= {"submitOrder"})
	
	public void orderHistoryTest()
	{
		ProductCatalogue productcatalogue = landingPage.loginAlppication("akdhu@gmail.com", "Akshay7447@");
		
		Orderpage orderpage = productcatalogue.gotOrderPage();
		
		orderpage.verifyOrderDisplay(productName);
	}
	

	@DataProvider
	public Object[][] getData() throws IOException
	{
		
		List<HashMap<String, String>> data =getJsonDataToMap("C:\\Users\\akshay.dhumal\\eclipse-workspace\\SeleniumFrameworkDesign\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)} , {data.get(1)}};
	}
	
	
	/*
	@DataProvider
	public Object[][] getData()
	{
		
		return new Object[][] {{"akdhu@gmail.com","Akshay7447@","ZARA COAT 3"}, {"mayuridhumal@gmail.com","Akshay7447@","ADIDAS ORIGINAL"}};
		
	}
	
	*/
	
	
	//HashMap<String ,String> map  = new HashMap<String ,String>();
	//	map.put("email", "akdhu@gmail.com");
	//	map.put("password", "Akshay7447@");
	//	map.put("product", "ZARA COAT 3");
		
	//	HashMap<String ,String> map1  = new HashMap<String ,String>();
		
	//	  map1.put("email", "mayuridhumal@gmail.com");
	//	  map1.put("password", "Akshay7447@");
	//	  map1.put("product", "ADIDAS ORIGINAL");
	
	
}
