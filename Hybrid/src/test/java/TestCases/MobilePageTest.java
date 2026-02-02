package TestCases;

import java.time.Duration;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.LaunchPage;
import Pages.Mobilepage;
import Pages.ProductPage;
import TestBase.BaseTest;

public class MobilePageTest extends BaseTest {
	LaunchPage lp;
	Mobilepage mp;
	ProductPage pp;

	public MobilePageTest() throws Throwable {
		super();
	}

	@BeforeMethod
	public void setup() throws Throwable {
		intilization();

		lp = new LaunchPage();
		mp = lp.search("mobile");
	}

	@Test(priority = 1)

	public void validateCheckBox() {
		mp.selectCheckbox();
		
	}
	@Test(priority = 2)
	public void captureinfo()
	{
		System.out.println(mp.textCapture());
	}
	
	@Test(priority = 3)
	public void validateProductTest() throws Throwable
	{
	   pp=mp.product();
	}

	
}
