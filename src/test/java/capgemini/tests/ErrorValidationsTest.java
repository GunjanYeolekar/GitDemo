package capgemini.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import capgemini.TestComponents.BaseTest;
import capgemini.TestComponents.Retry;
import capgemini.pageobjects.CartPage;
import capgemini.pageobjects.CheckoutPage;
import capgemini.pageobjects.LandingPage;
import capgemini.pageobjects.ProductCatalogue;
import capgemini.pageobjects.confirmationPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import capgemini.pageobjects.LandingPage;

public class ErrorValidationsTest extends BaseTest
{
	//public static void main(String[] args) throws InterruptedException{
	
	@Test(groups = {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException
	{
		//String productName = "ZARA COAT 3";
		landingPage.loginApplication("anshika@gmail.com", "Iamki000");
		Assert.assertEquals("Incorrect email password.", landingPage.getErrorMessage());	
	}
	
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException
	{
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("priyadarshi0789@gmail.com", "Priya@123");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);		
	}
}
