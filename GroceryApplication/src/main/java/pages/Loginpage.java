package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.Waitutility;

public class Loginpage
{

	
	public WebDriver driver;
	
	Waitutility wait=new Waitutility();
	
	public Loginpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="username")WebElement username;
	@FindBy(name="password")WebElement password;
	@FindBy(xpath="//button[@type='submit']")WebElement login;
	@FindBy(xpath="//p[text()='Admin Users']")WebElement adminblock;
	@FindBy(xpath="//b[text()='7rmart supermarket']")WebElement text;
	
	public Loginpage enterusernameonusernamefield(String userNameValue)
	{
		
		username.sendKeys(userNameValue);
		return this;
	}
	
	public Loginpage enterpasswordonpasswordfiled(String PasswordValue)
	{
		password.sendKeys(PasswordValue);
		return this;
	}
	
	public Homepage enterloginonloginbuttonfiled()
	{
		wait.waitUntilElementToBeClickable(driver, login);
		login.click();
		return new Homepage(driver);
	}
	
	public boolean validatelogin()
	{
		return adminblock.isDisplayed();
	}
	
	public String istitledisplayed()
	{
		return text.getText();
	}
	

}
