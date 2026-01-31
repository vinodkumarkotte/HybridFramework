package testCases;

import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.W3LoginPage;

public class W3LoginTest extends BaseClass{
	
	@Test
	public void LoginTest() throws IOException, InterruptedException {
		driver.get(W3SchoolsURL);
		driver.manage().window().maximize();
		W3LoginPage lp = new W3LoginPage(driver);
		lp.setUserName(username);
		System.out.println("Username filled");
		lp.setPassword(password);
		System.out.println("Password filled");
		lp.clickLogin();
		System.out.println("Login Button clicked");
		
		//implicit wait
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(10000);
		//Exlpicit Wait - WebDriverWait
		//WebElement dashboard = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/main/div[2]/div[1]/div/nav/a[8]/div/p")));
		
		/***
		//fluent wait
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				  .withTimeout(Duration.ofSeconds(30))
				  .pollingEvery(Duration.ofSeconds(5));
				 // .ignoring(NoSuchElementException.class);
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("certificates-link")));
		
		***/
		
		String Title =  driver.getTitle();
		System.out.println("Tiitle is : "+Title);
		
		
		
		
	/***
		Screenshot();
		System.out.println("Dashboard Screen Taken in Screenshots");
		if(driver.getTitle().equals("Log in - W3Schools")) {
			Assert.assertTrue(true);
			System.out.println("Title get Confirmed");
			Screenshot();
		}
		else {
			Assert.assertFalse(false);
		}
		
		
		***/
		
		//implicitlyWait()
		//pageLoadTimeout()
		//setScriptTimeout()
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(55));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("id"))));
		
		
		
		Thread.sleep(3000);
		Screenshot();
		System.out.println("Dashboard Screen Taken in Screenshots");
		driver.close();
	
		
	}

}
