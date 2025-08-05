package Amey_u.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Amey_u.AbstractComponents.AbstractComponents;

public class confirmationPage extends AbstractComponents {

WebDriver driver;
	
	public confirmationPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}
	
	

	@FindBy(css=".hero-primary")
	WebElement confirmMessage;
	
	public String getConfirmMessage()
	{
		return confirmMessage.getText();
	}



}
