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

public class OrderPage extends AbstractComponents{
	
WebDriver driver;
	
	public OrderPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}

	//PageFactory

		@FindBy(css=".totalRow button")
		WebElement products;
		
		@FindBy(css="tr td:nth-child(3)")
		static
		List<WebElement> productNmaes;

			

		public Boolean verifyOrderDisplay(String productName)
		{
			
			Boolean match = productNmaes.stream().anyMatch(Product -> Product.getText().equals(productName));
			return match;
		}
}
