package utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Pageutility
{
	public void selectDragDropWithValue(WebElement element, String value)
	{
		
		Select object=new Select(element);
		object.selectByValue(value);
	}
	
	public void selectDragDropWithindex(WebElement element, int index)
	{
		Select object=new Select(element);
		object.selectByIndex(index);
	}
	
	public void selectbyvisibletext(WebElement element, String text)
	{
		Select object=new Select(element);
		object.selectByVisibleText(text);
	}
	
	public void checkboxclick(WebElement checkbox)
	{
		checkbox.click();
	}
	
	public void radiobuttonclick(WebElement radiobutton)
	{
		radiobutton.click();
	}
	
	
	
}
