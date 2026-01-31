package practices;

import java.util.Set;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseClass;

public class WindowHandling extends BaseClass{
	
	
	@Test
	
	public void WindowHandle() {

	// Step 1: Open LinkedIn login page
	driver.get("https://demoqa.com/browser-windows");
	driver.manage().window().maximize();
	// Step 2: Store the parent window handle
	String parentWindow = driver.getWindowHandle();
	System.out.println("Parent Window Handle: " + parentWindow);

	// Step 3: Click on the "new Tab" button
	driver.findElement(By.id("tabButton")).click();

	// Step 4: Get all window handles
	Set<String> allWindowHandles = driver.getWindowHandles();
	System.out.println("All Window Handles: " + allWindowHandles);

	// Step 5: Iterate through the window handles and switch to the child window (Google login window)
	for (String windowHandle : allWindowHandles) {
	    if (!windowHandle.equals(parentWindow)) {
	        // Switch to Google login window
	        driver.switchTo().window(windowHandle);
	        System.out.println("Switched to New Window");
	        
	        // Step 6: Perform actions in the New Tab window 
	        driver.findElement(By.id("sampleHeading")).click();
	        String newWindowTitle = driver.getTitle();
	        System.out.println("New Window Title is : "+newWindowTitle);
	        
	    }
	}

	// Step 7:  switch back to the Parent window
	driver.switchTo().window(parentWindow);
	System.out.println("Switched back to Parent Window");
	}

}
