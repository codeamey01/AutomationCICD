package Amey_u.Selemium_frameworkdesign.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Amey_u.Selemium_frameworkdesign.TestComponents.BaseTest;
import Amey_u.Selemium_frameworkdesign.TestComponents.Retry;
import Amey_u.pageObjects.CartPage;
import Amey_u.pageObjects.ProductCatalogue;

public class ErrorValidationsTests extends BaseTest {
	
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException
	{

		String productName = "ZARA COAT 3";
		landingpage.loginApplication("bbbestQA@gmail.com", "Iamthebest10");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());;
	
	}
	
	
	@Test
	public void ProductErrorvalidation() throws IOException, InterruptedException
	{

		String productName = "ZARA COAT 3";

		ProductCatalogue productCatalogue = landingpage.loginApplication("bestQA@gmail.com", "Iamthebest10");

		List<WebElement> products = productCatalogue.getProductsList();
		productCatalogue.addProductToCart(productName);

		CartPage cartPage = productCatalogue.goToCartPage();

		System.out.println(CartPage.checkItemAddedToCart(productName));
		Assert.assertFalse(CartPage.checkItemAddedToCart("ZARA COAT 333"));
	
	}
	
}
