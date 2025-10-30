package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;

public class Managenewspage
{
	public WebDriver driver;
	
	public Managenewspage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}	
		@FindBy(xpath="//a[text()=' New']")WebElement newsnew;
		@FindBy(xpath="//textarea[@id='news']")WebElement textfieldnews;
		@FindBy(xpath="//button[text()='Save']")WebElement savenews;
		@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']")WebElement searchnews;
		@FindBy(xpath="//input[@class='form-control']")WebElement searchtitle;
		@FindBy(xpath="//button[@class='btn btn-danger btn-fix']")WebElement search;
		@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")WebElement assertnews;
		@FindBy(xpath="//td[text()='Cold climate']")WebElement assertsearch;
		
		public Managenewspage newnews()
		{
			newsnew.click();
			return this;
		}
		
		public Managenewspage  addingtext(String text)
		{
			textfieldnews.sendKeys(text);
			return this;
			
		}
		
		public Managenewspage savingnews()
		{
			savenews.click();
			return this;
		}
		
		public Managenewspage newssearch()
		{
			searchnews.click();
			return this;
		}
		
		public Managenewspage newstitlesearch(String text)
		{
			searchtitle.sendKeys(text);
			return this;
		}
		
		public Managenewspage search()
		{
			search.click();
			return this;
		}
		
		public boolean assertnewuseradd()
		{
			return assertnews.isDisplayed();
		}
		
		public boolean assertsearch()
		{
			return assertsearch.isDisplayed();
		}
		
		
}
