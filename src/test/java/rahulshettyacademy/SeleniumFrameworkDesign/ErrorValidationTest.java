package rahulshettyacademy.SeleniumFrameworkDesign;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.ProductCatalogue;

public class ErrorValidationTest extends BaseTest {

	@Test(groups = {"ErrorHandlings"}, retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException {
		// TODO Auto-generated method stu

		

		 landingPage.loginAlppication("akdhuv@gmail.com", "Akshasdy7447@");
		
		Assert.assertEquals("Incorrect email  password.",landingPage.getErrorMessage());

	}
	
	
	@Test
	public void PrdocutErrorValidation() throws IOException {
		// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";
		

		ProductCatalogue productcatalogue = landingPage.loginAlppication("mayuridhumal@gmail.com", "Akshay7447@");

		List<WebElement> products = productcatalogue.getProdcutList();
		productcatalogue.addProductToCart(productName);
		CartPage cartpage = productcatalogue.gotCartPage();

		boolean match = cartpage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		


	}

}
