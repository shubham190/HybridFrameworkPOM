package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import TestBase.BaseTest;

public class LaunchPage extends BaseTest{

	//page Factory -Object Repoistory

	@FindBy(id = "nav-main")
	WebElement Tiitlebox;
	
	@FindBy(linkText = "Mobiles")
	WebElement mobilelink;
	
	@FindBy(id="twotabsearchtextbox")
	WebElement EnterText;
	
	@FindBy(id="nav-search-submit-button")
	WebElement clicksubmit;
	
	
	//Iitilization of page object
	public LaunchPage() throws Throwable
	{
		PageFactory.initElements(driver,this);
		
	}
	
	//Actions
	
	public String GetTittle()
	{
	 return driver.getTitle();
	}
	

	public Boolean validateGrid()
	{
		return Tiitlebox.isDisplayed();
	}
	
	public Mobilepage search(String Enter) throws Throwable
	{
		EnterText.sendKeys(Enter);
		clicksubmit.click();
		
		return new Mobilepage();
		
		
	}
}
