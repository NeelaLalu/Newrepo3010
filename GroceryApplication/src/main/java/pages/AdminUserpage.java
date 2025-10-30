package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.Pageutility;

public class AdminUserpage
{
public WebDriver driver;

Pageutility pageutility=new Pageutility();
	
	public AdminUserpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//p[text()='Admin Users']")WebElement adminuser;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']")WebElement newbutton;
	@FindBy(xpath="//input[@id='username']")WebElement username;
	@FindBy(xpath="//input[@id='password']")WebElement password;
	@FindBy(xpath="//select[@id='user_type']")WebElement usertype;
	@FindBy(xpath="(//button[@class='btn btn-block-sm btn-danger'])[2]")WebElement save;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']")WebElement search;
	@FindBy(xpath="//input[@class='form-control']")WebElement usernew;
	@FindBy(xpath="//select[@class='form-control']")WebElement usertypenew;
	@FindBy(xpath="//button[@class='btn btn-block-sm btn-danger'][1]")WebElement searchnew;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-warning']")WebElement reset;
	//@FindBy(xpath="//select[@id='ut']")WebElement usertypenew;
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")WebElement newuser;
	@FindBy(xpath="//td[text()='neela']")WebElement usersearch;
	@FindBy(xpath="//td[text()='bart.koelpin']")WebElement assertreset;
	
	
	
	
	
	public AdminUserpage newclick()
	{
		newbutton.click();
		return this;
	}
	
	
	public AdminUserpage usertype(String username1)
	{
		username.sendKeys(username1);
		return this;
	}
	
	
	public AdminUserpage passwordtype(String password1)
	{
		password.sendKeys(password1);
		return this;
		
	}
	
	
	public AdminUserpage usertypeclick()
	{
		//pageutility.selectDragDropWithValue(usertype, "staff");for replacing code by pageutility
		usertype.click();
		Select select=new Select(usertype);
		select.selectByValue("staff");
		return this;
		
	}
	
	
	public AdminUserpage saveclick()
	{
		save.click();
		return this;
	}
	
	public AdminUserpage searchclick()
	{
		search.click();
		return this;
	}
	
	public AdminUserpage usernewclick(String username1)
	{
		usernew.sendKeys(username1);
		return this;
	}
	
	
	public AdminUserpage usertypenew()
	{
		//Select select=new Select(usertypenew);
		//select.selectByValue("staff");
		pageutility.selectDragDropWithValue(usertypenew, "staff");//called by pageutility object
		return this;
	}
	
	public AdminUserpage searchnew()
	{
		searchnew.click();
		return this;
	}
	
	public AdminUserpage reset()
	{
		reset.click();
		return this;
	}
	
	public boolean assertnewuseradd()
	{
		return newuser.isDisplayed();
	}
	
	public boolean assertusersearch()
	{
		return usersearch.isDisplayed();
	}
	
	public boolean assrtreset()
	{
		return assertreset.isDisplayed();
		
	}
	
}
