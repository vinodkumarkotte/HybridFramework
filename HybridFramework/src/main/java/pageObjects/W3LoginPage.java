package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class W3LoginPage {
	
	WebDriver Localdriver;
	
	public W3LoginPage(WebDriver driver){
		Localdriver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(name = "email")@CacheLookup WebElement textUserName;
	@FindBy(name= "password")@CacheLookup WebElement textPassword;
	@FindBy(xpath = "//*[@id=\"root\"]/div[2]/div/div[1]/div/div[2]/div/div[5]/div/form/div[3]/button[2]")@CacheLookup WebElement BLogin;
	
	@FindBy(name = "button")@CacheLookup WebElement but;
	

	
	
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


