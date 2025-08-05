package Amey_u.Selemium_frameworkdesign.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Amey_u.Selemium_frameworkdesign.TestComponents.BaseTest;
import Amey_u.pageObjects.CartPage;
import Amey_u.pageObjects.CheckoutandPayment;
import Amey_u.pageObjects.OrderPage;
import Amey_u.pageObjects.ProductCatalogue;
import Amey_u.pageObjects.confirmationPage;

public class SubmitorderTest extends BaseTest {
	
//	String productName = "ZARA COAT 3";
	@Test(dataProvider="getData",groups="Purchase")
	public void SubmitOrder(HashMap<String,String> input) throws IOException, InterruptedException
	{

		ProductCatalogue productCatalogue = landingpage.loginApplication(input.get("email"), (input.get("password")));

		List<WebElement> products = productCatalogue.getProductsList();
		productCatalogue.addProductToCart(input.get("product"));

		CartPage cartPage = productCatalogue.goToCartPage();

		System.out.println(CartPage.checkItemAddedToCart(input.get("product")));
		Assert.assertTrue(CartPage.checkItemAddedToCart(input.get("product")));
		System.out.println("checkout");
		CheckoutandPayment checkoutandPayment = cartPage.goTocheckoutpage();
		checkoutandPayment.selectCountry("India");

		confirmationPage confirmationpage = checkoutandPayment.placeOrder();

		String confirmMsg = confirmationpage.getConfirmMessage();
		Assert.assertTrue((confirmMsg).equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		System.out.println("orderplaced");


	}
	
	@Test(dataProvider="getData",dependsOnMethods= {"SubmitOrder"})
	public void OrderHistoryTest(HashMap<String,String> input)
	{
		ProductCatalogue productCatalogue = landingpage.loginApplication("bestQA@gmail.com", "Iamthebest10");
		OrderPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(input.get("product")));
	}
	
	@DataProvider
	public Object[][] getData() throws IOException
	{

		
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")
				+ "\\src\\test\\java\\Amey_u\\Selemium_frameworkdesign\\data\\PurchaseOrder.json");
		return new Object[] [] {{data.get(0)},{data.get(1)}};
	}

	//HashMap<String,String> map = new HashMap<String,String>();
	//map.put("email", "bestQA@gmail.com");
	//map.put("password", "Iamthebest10");
	//map.put("product", "ZARA COAT 3");
	//
	//HashMap<String,String> map1 = new HashMap<String,String>();
	//map1.put("email", "bestQA@gmail.com");
	//map1.put("password", "Iamthebest10");
	//map1.put("product", "ADIDAS ORIGINAL");
}