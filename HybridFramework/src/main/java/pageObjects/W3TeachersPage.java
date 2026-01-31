package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class W3TeachersPage  {
	
	//WebDriver Localdriver;
	
	public W3TeachersPage(WebDriver driver) {
		//Localdriver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "/html/body/main/div[2]/div[1]/div/nav/a[8]/div/p")@CacheLookup WebElement teacher;
	
	public void clickTeachers() {
		teacher.click();
	}
	

}
