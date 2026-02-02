package TestCases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.LaunchPage;
import Pages.Mobilepage;
import Pages.ProductPage;
import TestBase.BaseTest;

public class ProductPageTest  extends BaseTest{
	
	LaunchPage lp;
	Mobilepage mp;
	ProductPage pp;
	
	public ProductPageTest() throws Throwable {
		super();
		// TODO Auto-generated constructor stub
	}
	

	@BeforeMethod
	public void setup() throws Throwable {
		intilization();
		lp = new LaunchPage();
		mp = lp.search("mobile");
		pp=mp.product();

		
	}
	
	@Test
	public void ValidateMouseCursor()
	{
		pp.MoveCursor();
		
	}

	
	
	

}
