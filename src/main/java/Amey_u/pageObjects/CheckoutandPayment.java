package Amey_u.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Amey_u.AbstractComponents.AbstractComponents;

public class CheckoutandPayment extends AbstractComponents{
	
WebDriver driver;
	
	public CheckoutandPayment(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}

	//PageFactory

//		@FindBy(css=".totalRow button")
//		WebElement products;
//		
//		@FindBy(css=".cartSection h3")
//		static
//		List<WebElement> cartProducts;
		
		@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
		WebElement selectCountry;
		
		@FindBy(xpath="//input[@placeholder='Select Country']")
		WebElement country;
		
		@FindBy(css=".action__submit")
		WebElement placeorder;
		
		By countryDropDown = By.cssSelector(".list-group");
	
		public void selectCountry(String countryName) 
		{
			Actions a = new Actions(driver);
			a.sendKeys(country,countryName).build().perform();
			waitForElementtoAppear(countryDropDown);
			selectCountry.click();
		}
		
		public confirmationPage placeOrder() 
		{
			placeorder.click();
			
			return new confirmationPage(driver);
		}
}
