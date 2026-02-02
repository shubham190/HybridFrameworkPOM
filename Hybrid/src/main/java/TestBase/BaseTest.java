package TestBase;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import Util.TestUtil;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
 public static	WebDriver driver;
 public static Properties prop;
 
 
//Define constructor	
 public	BaseTest() throws Throwable
	{
		try {
			prop=new Properties();
			FileInputStream fis=new FileInputStream("E:\\Eclispe workspaceOCT2025\\Hybrid\\src\\main\\"
					+ "java\\config\\config.properties");
			prop.load(fis);	
		}
		catch(FileNotFoundException exception)
		{
			System.out.println(exception.getStackTrace());
		}
	}
 
 public static void intilization()
 {
	 String browserName=prop.getProperty("browser");
	 if(browserName.equals("chrome"))
	 {
		 WebDriverManager.chromedriver().setup();
		 driver=new ChromeDriver();
	 }
	 else if (browserName.equals("edge")) {
		 
		 WebDriverManager.edgedriver().setup();
		 driver=new EdgeDriver();
	}
	 driver.manage().window().maximize();
	 driver.manage().deleteAllCookies();
	 driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestUtil.pageLoad));
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestUtil.implicitywait));
	 
	 driver.get(prop.getProperty("url"));
 }

}
