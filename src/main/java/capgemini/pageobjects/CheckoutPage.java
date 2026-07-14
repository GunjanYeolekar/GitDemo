package capgemini.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import capgemini.AbstractComponenets.AbstractComponent;

public class CheckoutPage extends AbstractComponent
{
	WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{
		super(driver);
		//Initialization
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory
	@FindBy(css = "[placeholder='Select Country']")
	WebElement country;
	
	@FindBy(css = ".action__submit")
	WebElement submit;
	
	@FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
	WebElement selectCountry;
	
	By results = By.cssSelector(".ta-results");
	
	public void selectCountry(String countryName)
	{
		Actions a = new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		waitForElementToAppear(results);
		selectCountry.click();	
	}
	
	public confirmationPage submitOrder()
	{
		//submit.click();

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", submit);
		 waitForElementToBeClickable(submit);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
            
		return new confirmationPage(driver);
	}
	
	
	
	
	
	

}
