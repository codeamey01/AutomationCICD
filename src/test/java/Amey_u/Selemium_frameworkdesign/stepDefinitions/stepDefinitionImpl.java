package Amey_u.Selemium_frameworkdesign.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Amey_u.Selemium_frameworkdesign.TestComponents.BaseTest;
import Amey_u.pageObjects.CartPage;
import Amey_u.pageObjects.CheckoutandPayment;
import Amey_u.pageObjects.LandingPage;
import Amey_u.pageObjects.ProductCatalogue;
import Amey_u.pageObjects.confirmationPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinitionImpl extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public CartPage cartPage;
	public confirmationPage confirmationpage;

	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		landingPage = launchApplication();
	}

	@Given("^Logged in with username (.+) and Password (.+)$")
	public void logged_in_username_and_password(String username, String password) {
		productCatalogue = landingpage.loginApplication(username, password);
	}

	@When("^I add product (.+) from Cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException {
		List<WebElement> products = productCatalogue.getProductsList();
		productCatalogue.addProductToCart(productName);
	}

	@When("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_order(String productName) {
		cartPage = productCatalogue.goToCartPage();

		System.out.println(CartPage.checkItemAddedToCart(productName));
		Assert.assertTrue(CartPage.checkItemAddedToCart(productName));
		System.out.println("checkout");
		CheckoutandPayment checkoutandPayment = cartPage.goTocheckoutpage();
		checkoutandPayment.selectCountry("India");

		confirmationpage = checkoutandPayment.placeOrder();
	}

	@Then("{string} is displayed on confirmationpage")
	public void message_is_displayed_confirmationpage(String string) {
		String confirmMsg = confirmationpage.getConfirmMessage();
		Assert.assertEquals(confirmMsg, string);
		driver.close();
	}
	
	@Then("{string} message is displayed")
	public void message_is_displayed(String string) {
		Assert.assertEquals(string, landingpage.getErrorMessage());;
		driver.close();
	}
	
	
	
}
