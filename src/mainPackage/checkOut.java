package mainPackage;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import pageObjects.Actions;
import pageObjects.Assertions;

public class checkOut extends Actions{
	
	Assertions assertion = new Assertions();
	String email = "batoolabdallah09@gmail.com";
	String password ="Batool12";
	
	@BeforeSuite
	public void setup() {
		maximizeBrowser();
		loginToAutomationExerciseAndNavigateToHomePage(email,password);
	}
	
	@Test(description = "Validate that the user can checkout successfully")
	public void checkOutFunctionality() throws InterruptedException {
		selectRandomProduct();
		Thread.sleep(1000);
		clickOnViewCart();
		updateProductQuantityTobetwo();
		Thread.sleep(1000);
		clickOnViewCart();
		clickOnCheckout();
		clickOnPlaceOrder();
		Thread.sleep(1000);
		fillPaymentData();
		clickOnPayAndConfirmOrder();
		printConfirmMessageOnConsole();
	}
	
	@AfterSuite
	public void afterTest() {
		closeBrowser();
	}
}
