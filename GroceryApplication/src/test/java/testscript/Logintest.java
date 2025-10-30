package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import automationcore.Testngbase;
import constants.Constant;
import pages.Homepage;
import pages.Loginpage;
import utilities.excelutility;

public class Logintest extends Testngbase
{
	
	Homepage home;
	
	@Test(priority=1,description="user is trying to login with valid credentials",groups={"Smoke"})
	public void validateUserLoginwithValidCredentials() throws IOException
	{
		String userNameValue=excelutility.getStringData(0, 0, "Loginpage");
		String PasswordValue=excelutility.getStringData(0, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterusernameonusernamefield(userNameValue).enterpasswordonpasswordfiled(PasswordValue);//chaining
		home=loginpage.enterloginonloginbuttonfiled();
		boolean validate1=loginpage.validatelogin();
		Assert.assertTrue(validate1,Constant.validcredentials);
		
	}
	
	
	@Test(priority=3,description = "user is trying to login with invalid username and valid password",retryAnalyzer=retry.Retry.class)
	public void validUsernameinvalidpassword() throws IOException
	{
		
		String userNameValue=excelutility.getStringData(1, 0, "Loginpage"); 
		String PasswordValue=excelutility.getStringData(1, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterusernameonusernamefield(userNameValue).enterpasswordonpasswordfiled(PasswordValue).enterloginonloginbuttonfiled();
		String expected="7rmart supermarket";
		String actual=loginpage.istitledisplayed();
		Assert.assertEquals(actual, expected,Constant.validuserinvalidpasswrd);
		
		
		
	}
	
	@Test(priority=2,description="user is trying to login with invalid username and valid password",groups={"Smoke"})
	public void invalidUsernamevalidpassword() throws IOException
	{
		
		String userNameValue=excelutility.getStringData(2, 0, "Loginpage");
		String PasswordValue=excelutility.getStringData(2, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterusernameonusernamefield(userNameValue).enterpasswordonpasswordfiled(PasswordValue).enterloginonloginbuttonfiled();
		String expected="7rmart supermarket";
		String actual=loginpage.istitledisplayed();
		Assert.assertEquals(actual, expected,Constant.invaliduservalidpasswrd);
		
		
	}
	
	@Test(priority=4,description="user is trying to login with both invalid credentials",dataProvider="loginProvider")
	
	public void invalidUsernameinvalidpassword(String userNameValue,String PasswordValue) throws IOException
	{
		
		//String userNameValue=excelutility.getStringData(3, 0, "Loginpage");
		//String PasswordValue=excelutility.getStringData(3, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterusernameonusernamefield(userNameValue).enterpasswordonpasswordfiled(PasswordValue).enterloginonloginbuttonfiled();
		String expected="7rmart supermarket";
		String actual=loginpage.istitledisplayed();
		Assert.assertEquals(actual, expected,Constant.invaliduserinvalidpasswrd);
		
		
	}
	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException
	{

	return new Object[][] { new Object[]{ "admin", "admin22" }, new Object[] { "admin123", "123" },
	// new Object[] {ExcelUtility.getStringData(3,
	// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
	};
	
	}
	
	
}
