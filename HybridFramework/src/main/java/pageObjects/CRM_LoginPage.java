package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CRM_LoginPage {
	
	WebDriver Localdriver;
	
	public CRM_LoginPage(WebDriver driver){
		Localdriver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(name = "email")@CacheLookup WebElement textUserName;
	@FindBy(name= "password")@CacheLookup WebElement textPassword;
	@FindBy(xpath = "//*[@id=\"ui\"]/div/div/form/div/div[3]")@CacheLookup WebElement BLogin;
	
	
	 public void setUserName(String uname) {
		textUserName.sendKeys(uname);
	}
	public void setPassword(String upass) {
		textPassword.sendKeys(upass);
	}
	public void clickLogin() {
		BLogin.click();
	}
	
}


