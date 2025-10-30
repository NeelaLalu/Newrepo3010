package constants;

public class Constant
{
	public static final String configFile=System.getProperty("user.dir")+"\\src\\main\\resources\\config.property";
	public static final String testData=System.getProperty("user.dir")+"\\src\\test\\resources\\Testdataa.xlsx";
	public static final String validcredentials="user is unable to login with valid credentials";//logintest1assert
	public static final String validuserinvalidpasswrd="user was able to login with invalid password";//logintest2assert
	public static final String invaliduservalidpasswrd="user was able to login with invalid password";//logintest3assert
	public static final String invaliduserinvalidpasswrd="user was able to login with invalid password";//logintest4assert
	public static final String userlogout="user was not able to logout successfully";//hometestassert1
	public static final String userabletoaddnewuser="user is not able to addnewuser";//adminusertest1assert
	public static final String userabletosearchaddeduser="user able to search added user";//adminusertest2assert
	public static final String userabletoreset="reset has not done";//adminusertest3assert
	public static final String userabletoaddnews="user not able to add new user";//managenewstest1assert
	public static final String userabletosearchnews="news added cannot be found";//managenewstest2assert
	
}
