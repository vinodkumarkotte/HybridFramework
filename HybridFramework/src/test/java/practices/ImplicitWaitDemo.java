package practices;

import java.time.Duration;

import org.openqa.selenium.By;

import org.testng.annotations.Test;

import base.BaseClass;

public class ImplicitWaitDemo extends BaseClass{

	@Test(enabled = false)
    public void implicitWaitExcercise() {
    	
       	driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

       	
        //This element will appear after 5 secs
        driver.findElement(By.id("enableAfter")).click();
        System.out.println("Hello, Its enabled Now");

        //close browser
        driver.close();
	}
	
}