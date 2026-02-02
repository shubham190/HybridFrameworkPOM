package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import TestBase.BaseTest;

public class ProductPage extends BaseTest  {

	public ProductPage() throws Throwable {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "(//a[@class='nav-a nav-hasArrow'])[2]")
	WebElement act;
	
	@FindBy(xpath = "(//a[text()='Lenovo'])[1]")
	WebElement clicklenovo;
	
	public void MoveCursor()
	{
		
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
		Actions acts=new Actions(driver);
		
		 
		
		 WebElement laptopsAccessories = wait.until(
			        ExpectedConditions.visibilityOfElementLocated(
			            By.xpath("(//a[contains(@class,'nav-hasArrow')])[2]/span[1]")
			        ));
		 
		 acts.moveToElement(laptopsAccessories).perform();
	}
	
	
	

}
