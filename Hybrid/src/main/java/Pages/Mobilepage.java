package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import TestBase.BaseTest;

public class Mobilepage  extends BaseTest{

	public Mobilepage() throws Throwable {
		PageFactory.initElements(driver,this);
		
	}
	
	//pageFactoy 
	@FindBy(xpath = "//span[text()='Redmi']/../div/label")
	WebElement checkbox;
	
	@FindBy(xpath ="//div[@class='s-main-slot s-result-list s-search-results sg-row']")
	WebElement capture;
	
	//span[text()='Redmi']//preceding-sibling::div
	//span[text()='Redmi']//ancestor::li/span/a/div
	//div[@class='s-main-slot s-result-list s-search-results sg-row']
	
	@FindBy(xpath="(//h2[@class='a-size-medium a-spacing-none a-color-base a-text-normal'])[1]")
	WebElement clickmobile;
	
	
	//page Action
	public void selectCheckbox()
	{
		checkbox.click();
	}
	
	public String textCapture()
	{
		return capture.getText();
	}

	public ProductPage product() throws Throwable
	{
		clickmobile.click();
		
		return new ProductPage();
	}
}
