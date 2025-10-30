package testscript;

import java.io.IOException;
import java.lang.invoke.ConstantBootstraps;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationcore.Testngbase;
import constants.Constant;
import pages.Homepage;
import pages.Loginpage;
import utilities.excelutility;
import org.openqa.selenium.WebDriver;

public class Hometest extends Testngbase
{
	Homepage homepage;

	@Test(description="user is trying to logout")
	public void verifyuserisabletosuccessfullyloggedout() throws IOException
	{
			String userNameValue=excelutility.getStringData(0, 0, "Loginpage");
			String PasswordValue=excelutility.getStringData(0, 1, "Loginpage");
			Loginpage loginpage=new Loginpage(driver);
			loginpage.enterusernameonusernamefield(userNameValue).enterpasswordonpasswordfiled(PasswordValue);
			homepage=loginpage.enterloginonloginbuttonfiled();
		
			//Homepage homepage=new Homepage(driver);we are chaining below by creating ref for homepage
			homepage.adminbutton().logoutbutton();
			String expected="7rmart supermarket";
			String actual=homepage.istitledisplayed();
			Assert.assertEquals(actual, expected,Constant.userlogout);
	}
	
	
}
