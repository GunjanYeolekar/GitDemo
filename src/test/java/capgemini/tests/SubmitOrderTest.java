package capgemini.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import capgemini.TestComponents.BaseTest;
import capgemini.pageobjects.CartPage;
import capgemini.pageobjects.CheckoutPage;
import capgemini.pageobjects.LandingPage;
import capgemini.pageobjects.OrderPage;
import capgemini.pageobjects.ProductCatalogue;
import capgemini.pageobjects.confirmationPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import capgemini.pageobjects.LandingPage;

public class SubmitOrderTest extends BaseTest
{
	//public static void main(String[] args) throws InterruptedException{
	
	String productName = "ZARA COAT 3";
	
	@Test(dataProvider="getData", groups="Purchase")
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException
	{
		//LandingPage landingPage = launchApplication();
		//WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.manage().window().maximize();
		//LandingPage landingPage = new LandingPage(driver);
		//landingPage.goTo();
		
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		
		confirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		System.out.println("✅ Order placed successfully: " + confirmMessage);
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		//driver.close();		
	}
	
	//To verify ZARA COAT 3 is displaying in orders
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest()
	{
		//"ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("anshika@gmail.com", "Iamking@000");
		OrderPage ordersPage = productCatalogue.goToOrderPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));		
	}
	
	
	
	//Extent reports
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		//HashMap<String,String> map = new HashMap<String,String>();
		//map.put("email", "priyadarshi0789@gmail.com");
		//map.put("password", "Priya@123");
		//map.put("product", "ZARA COAT 3");
		
		//HashMap<String,String> map1 = new HashMap<String,String>();
		//map1.put("email", "gunjanyeolekar@gmail.com");
		//map1.put("password", "Rahul@123");
		//map1.put("product", "ADIDAS ORIGINAL");
		
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java///capgemini/data//PurchaseOrder.json");
		return new Object[][]  {{data.get(0)}, {data.get(1) } };
		
		//return new Object[][] {{map}, {map1} };
	}
}
