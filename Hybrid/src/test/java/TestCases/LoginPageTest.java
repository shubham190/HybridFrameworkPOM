package TestCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Pages.Mobilepage;
import Pages.LaunchPage;
import TestBase.BaseTest;
import Util.TestUtil;

public class LoginPageTest extends BaseTest {
	
	LaunchPage lp;
	Mobilepage mp;

	public LoginPageTest() throws Throwable {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@BeforeMethod
	public void setup() throws Throwable
	{
		intilization();
		
		 lp=new LaunchPage();
	}
	
	@Test(priority = 1)
	public void verifyTittle()
	{
		String tittle=lp.GetTittle();
		Assert.assertEquals(tittle,"onlie shopping");
		System.out.println(tittle);
	}
	
	@Test(priority=2)
	public void VerifyGrid()
	{
		System.out.println(lp.validateGrid());
	}
	
	
		
	@DataProvider()
	public Object[][] getExcelData() throws Throwable {

		TestUtil util = new TestUtil("search"); // Excel sheet name
		    return util.getTestData();
		}

	
	@Test(priority = 3,dataProvider = "getExcelData")
	public void Searchresult(String searchbar) throws Throwable
	{
		mp=lp.search(searchbar);
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}

}
