package pageObjects;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.constants;

public class Actions implements constants {
	Random randomNumber = new Random();
	 int index = randomNumber.nextInt(10);
	public void maximizeBrowser() {
		driver.manage().window().maximize();
	}

	public void loginToAutomationExerciseAndNavigateToHomePage(String myEmail, String password)
	{
		driver.get("https://automationexercise.com/login");
		driver.findElement(By.cssSelector("[data-qa=login-email]")).sendKeys(myEmail);
		driver.findElement(By.cssSelector("[data-qa=login-password]")).sendKeys(password);
		driver.findElement(By.cssSelector("[data-qa=login-button]")).click();
	}
	 public void selectRandomProduct()
	 {
		 
		 WebElement product = driver.findElement(By.cssSelector("[data-product-id='" + index + "']"));
		 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", product);
	 }
	 public void clickOnViewCart()
	 {
		 WebElement viewCart = driver.findElement(By.id("cartModal")).findElement(By.cssSelector("a[href='/view_cart']"));
		 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewCart);
		 
	 }
	 public void updateProductQuantityTobetwo()
	 {
		 WebElement product = driver.findElement(By.cssSelector("a[href='/product_details/"+index+"']"));
		 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", product);
		 driver.findElement(By.cssSelector(".btn-default.cart")).click();
	 }
	 public void clickOnCheckout()
	 {
		 WebElement checkOut = driver.findElement(By.className("check_out"));
		 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkOut);
	 }
	 public void clickOnPlaceOrder()
	 {
		 WebElement placeOrder = driver.findElement(By.className("check_out"));
		 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", placeOrder);
	 }
	 public void fillPaymentData()
	 {
		 driver.findElement(By.cssSelector("[data-qa=name-on-card]")).sendKeys("Batool");
		 driver.findElement(By.cssSelector("[data-qa=card-number]")).sendKeys("123456789");
		 driver.findElement(By.cssSelector("[data-qa=cvc]")).sendKeys("123");
		 driver.findElement(By.cssSelector("[data-qa=expiry-month]")).sendKeys("11");
		 driver.findElement(By.cssSelector("[data-qa=expiry-year]")).sendKeys("2027");
	 }
	 public void clickOnPayAndConfirmOrder()
	 {
		 WebElement submit = driver.findElement(By.className("submit-button"));
		 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
	 }
	
	public void closeBrowser() {
     	driver.close();

	}
	public void printConfirmMessageOnConsole()
	{
		String msg = "Congratulations! Your order has been confirmed!";
		System.out.println(msg);
	}
	
	
	
	
	
	
	
}