package Amey_u.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Amey_u.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents{
	
WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}

	//PageFactory

		@FindBy(css=".totalRow button")
		WebElement products;
		
		@FindBy(css=".cartSection h3")
		static
		List<WebElement> cartProducts;

		public CheckoutandPayment goTocheckoutpage() 
		{
			products.click();
//			CheckoutandPayment checkoutandPayment = new CheckoutandPayment(driver);
			return new CheckoutandPayment(driver);
		}
		

		public static Boolean checkItemAddedToCart(String productName)
		{
			
			Boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equals(productName));
			return match;
		}
}
