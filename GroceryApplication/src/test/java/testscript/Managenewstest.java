package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationcore.Testngbase;
import constants.Constant;
import pages.Homepage;
import pages.Loginpage;
import pages.Managenewspage;
import utilities.excelutility;

public class Managenewstest extends Testngbase
{

	Homepage homepage;
	Managenewspage newspage;
	
	@Test(description="user is trying to add news")
	public void userisabletoaddnewnews() throws IOException
	{
		String userNameValue=excelutility.getStringData(0, 0, "Loginpage");
		String PasswordValue=excelutility.getStringData(0, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterusernameonusernamefield(userNameValue).enterpasswordonpasswordfiled(PasswordValue);
		homepage=loginpage.enterloginonloginbuttonfiled();
		
		//Homepage homepage=new Homepage(driver);
		newspage=homepage.newsmoreinf();
		
		//Managenewspage newspage=new Managenewspage(driver);
		
		String text=excelutility.getStringData(0, 0, "Newspage");
		newspage=newspage.newnews().addingtext(text).savingnews();
		boolean validate=newspage.assertnewuseradd();
		Assert.assertTrue(validate,Constant.userabletoaddnews);
		
	}
	
	
	@Test(description="user is trying to search the added news")
	public void userisabletosearchnews() throws IOException
	{
		
		String userNameValue=excelutility.getStringData(0, 0, "Loginpage");
		String PasswordValue=excelutility.getStringData(0, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterusernameonusernamefield(userNameValue).enterpasswordonpasswordfiled(PasswordValue);
		homepage=loginpage.enterloginonloginbuttonfiled();
		
		//Homepage homepage=new Homepage(driver);
		newspage=homepage.newsmoreinf();
	
		//Managenewspage newspage=new Managenewspage(driver);
		
		String text=excelutility.getStringData(0, 0, "Newspage");
		newspage.newssearch().newstitlesearch(text).search();
		boolean validate1=newspage.assertsearch();
		Assert.assertTrue(validate1,Constant.userabletosearchnews);
		
		
	}
	
	
}
