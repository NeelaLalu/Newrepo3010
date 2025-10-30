package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage 
{

	public WebDriver driver;
	
	public Homepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="(//a[@class='nav-link'])[2]")WebElement adminbutton;
	
	@FindBy(xpath="//i[@class='ace-icon fa fa-power-off']")WebElement logout;
	@FindBy(xpath="//p[text()='Admin Users']")WebElement adminuser;
	@FindBy(xpath="//p[text()='Manage News']")WebElement managenews;
	@FindBy(xpath="(//a[text()='More info '])[7]")WebElement newsmoreinfo;
	@FindBy(xpath="//b[text()='7rmart supermarket']")WebElement text1;
	@FindBy(xpath="//a[text()='More info ']")WebElement moreinfo;
	
	
	public Homepage adminbutton()
	{
		adminbutton.click();
		return this;
	
	}
	public Homepage logoutbutton()
	{
		logout.click();
		return this;
	}
	
	public Managenewspage newsmoreinf()
	{
		newsmoreinfo.click();
		return new Managenewspage(driver);		
	}
	
	public AdminUserpage moreinfo()
	{
		moreinfo.click();
		return new AdminUserpage(driver);
	}
	
	
	public String istitledisplayed()
	{
		return text1.getText();
	}
	
	
}
