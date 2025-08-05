package Amey_u.Selemium_frameworkdesign.tests;

import java.time.Duration;
import java.time.temporal.TemporalAmount;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Amey_u.pageObjects.LandingPage;

public class Standalone_Test {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// Browse URL
		driver.get("https://rahulshettyacademy.com/client/");
		
		LandingPage landingpage = new LandingPage(driver);		
		// Login in to the e-commerce website
		driver.findElement(By.id("userEmail")).sendKeys("bestQA@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Iamthebest10");

		driver.findElement(By.id("login")).click();
		
		WebDriverWait waitLogin = new WebDriverWait(driver,Duration.ofSeconds(5));
		waitLogin.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		System.out.println(driver.findElement(By.cssSelector("#toast-container")).getText());
		// adding items to cart

//		Thread.sleep(3000);
		String productName="ZARA COAT 3";

		// listing the products
		List<WebElement> products = driver.findElements(By.cssSelector(".col-lg-4"));
		//filter the name of the product
		WebElement prod = (WebElement) products.stream().filter(product -> product.findElement(By.cssSelector("b"))
				.getText().equals(productName)).findFirst().orElse(null);
		
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		//wait for the toast message to appear
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		// wait for the loading animation disappear
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		//clicking on the cart button
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		Thread.sleep(3000);
		//checking if the item is added in the cart or not
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Thread.sleep(3000);
		Boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equals(productName));
		Assert.assertTrue(match);
		
		//clicking on checkout
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
//		//entering payment details
////		driver.findElement(By.xpath("//input[@fdprocessedid='4y8bsc']"));
//		String email = driver.findElement(By.cssSelector(".ng-touched")).getAttribute("value");
//		Assert.assertEquals(email, "bestQA@gmail.com");
//		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("India");
//		
//		// waiting for the countries dropdown to come
//		WebDriverWait waitCountry = new WebDriverWait(driver,Duration.ofSeconds(5));
//		waitCountry.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".list-group")));
		
		//entering payment details
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")), "India").build().perform();
		

		// waiting for the countries dropdown to come
		WebDriverWait waitCountry = new WebDriverWait(driver,Duration.ofSeconds(5));
		waitCountry.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".list-group")));
		
		driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		
		//submitting order
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		String confirmMessage= driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		System.out.println(driver.findElement(By.cssSelector(".hero-primary")).getText());
		
	}

}
