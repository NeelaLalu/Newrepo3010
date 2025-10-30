package automationcore;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constants.Constant;
import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.Screenshotutility;



public class Testngbase 
{
	Properties prop;
	FileInputStream file;
	public WebDriver driver;
	
	
	@BeforeMethod(alwaysRun=true)
	
	@Parameters("browsers")
	
	public void initializebrowser(String browsers) throws IOException
	{
		
		
		prop=new Properties();
		file=new FileInputStream(Constant.configFile);
		prop.load(file);
		if(browsers.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browsers.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browsers.equalsIgnoreCase("edge"))
			
		{
			//.clearResolutionCache().forceDownload().setup();
			WebDriverManager.edgedriver();
			driver=new EdgeDriver();
			
		}
		driver=new FirefoxDriver();
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@AfterMethod(alwaysRun=true)
	public void driverQuit(ITestResult iTestResult) throws IOException 
	{

		if (iTestResult.getStatus() == ITestResult.FAILURE) 
		{

			Screenshotutility  screenShot = new Screenshotutility ();
			screenShot.getScreenshot(driver, iTestResult.getName());
		}
	//driver.quit();

	}

	

}
