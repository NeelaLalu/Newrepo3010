package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationcore.Testngbase;
import constants.Constant;
import pages.AdminUserpage;
import pages.Homepage;
import pages.Loginpage;
import utilities.RandomdataUtility;
import utilities.excelutility;

public class AdminUsertest extends Testngbase
{
	Homepage homepage;
	AdminUserpage userpage;
	
	@Test(description="user is trying to add new user")
	public void verifyuserisabletoaddnewuser() throws IOException
	{
			String userNameValue=excelutility.getStringData(0, 0, "Loginpage");
			String PasswordValue=excelutility.getStringData(0, 1, "Loginpage");
			Loginpage loginpage=new Loginpage(driver);
			loginpage.enterusernameonusernamefield(userNameValue).enterpasswordonpasswordfiled(PasswordValue);
			homepage=loginpage.enterloginonloginbuttonfiled();
		
			//AdminUserpage userpage=new AdminUserpage(driver);
			userpage=homepage.moreinfo();
			//String username1=excelutility.getStringData(0, 0, "Adminpage");these are excel read steps
			//String password1=excelutility.getStringData(0, 1, "Adminpage");
			RandomdataUtility random=new RandomdataUtility();
			String username1=random.randomusername();//this is randomutility class way of getting random username and passwords
			String password1=random.randompassword();
			userpage.newclick().usertype(username1).passwordtype(password1).usertypeclick().saveclick();
			boolean validate1=userpage.assertnewuseradd();
			Assert.assertTrue(validate1,Constant.userabletoaddnewuser);
			
		
	}
	
	@Test(description="user is trying to search added user")
	public void verifywhetheruserisabletosearchnewlyaddeduser() throws IOException
	{
		
		String userNameValue=excelutility.getStringData(0, 0, "Loginpage");
		String PasswordValue=excelutility.getStringData(0, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterusernameonusernamefield(userNameValue).enterpasswordonpasswordfiled(PasswordValue);
		homepage=loginpage.enterloginonloginbuttonfiled();
		
		//AdminUserpage userpage=new AdminUserpage(driver);
		userpage=homepage.moreinfo();
		String username1=excelutility.getStringData(0, 0, "Adminpage");
		userpage.searchclick().usernewclick(username1).usertypenew().searchnew();
		boolean validate2=userpage.assertusersearch();
		//Assert.assertTrue(validate2,Constant.userabletosearchaddeduser);
		
		
		
	}
	
	
	@Test(description="user is trying to reset the list")
	public void verifywhetheruserisabletoresetuserlist() throws IOException
	{
		
		String userNameValue=excelutility.getStringData(0, 0, "Loginpage");
		String PasswordValue=excelutility.getStringData(0, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterusernameonusernamefield(userNameValue).enterpasswordonpasswordfiled(PasswordValue);
		homepage=loginpage.enterloginonloginbuttonfiled();
		
		//AdminUserpage userpage=new AdminUserpage(driver);
		userpage=homepage.moreinfo();
		userpage.reset();
		boolean validate3=userpage.assrtreset();
		Assert.assertTrue(validate3,Constant.userabletoreset);
		
	}
	
	
}
