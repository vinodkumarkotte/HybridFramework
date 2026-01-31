package base;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ReadConfig;

@Test

public class BaseClass {
	
	
	ReadConfig readconfig = new ReadConfig();
	
	public String W3SchoolsURL = readconfig.getW3ScoolsURL();
	//public String devURL = readconfig.getAppURL();
	//public String TestURL = readconfig.getAppURL();
	public String username = readconfig.getusername();
	public String password = readconfig.getpassword();
	public String CRMurl = readconfig.getCRMurl();
	public String CRMusername = readconfig.getusername();
	public String CRMpassword = readconfig.getpassword();
	
	public  WebDriver driver;
	
	
	public void Screenshot() throws IOException {
	
		File screenshotFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotFile, new File("./Screenshots\\screen.png")); 
	
	}
	
	public void MaximiseWindow() {
		driver.manage().window().maximize();
	}
	
	public  void ParentWindow() {

		String parentWindow = driver.getWindowHandle();
		//String parentWindow = driver.getWindowHandle();
		System.out.println("Parent Window Handle: " + parentWindow);
		
		
        
	}
	
	public void links() {
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		for (WebElement link : links) {
			System.out.println("Links are + " +link.getText());
		
			
		}
	}
	
	public void ChildWindow() {
		
		String parentWindow = driver.getWindowHandle();
		
		Set<String> allWindowHandles = driver.getWindowHandles();
		System.out.println("All Window Handles: " + allWindowHandles);

		// Step 5: Iterate through the window handles and switch to the child window (Google login window)
		for (String childWindow : allWindowHandles) {
		    if (!childWindow.equals(parentWindow)) {
		        // Switch to Google login window
		        driver.switchTo().window(childWindow);
		        System.out.println("Switched to New Window");
		        
		        // Step 6: Perform actions in the New Tab window 
		        driver.findElement(By.id("sampleHeading")).click();
		        String newWindowTitle = driver.getTitle();
		        System.out.println("New Window Title is : "+newWindowTitle);
		   
		    }
		    }
	}
	
	@BeforeClass
	
public void setup() {
		
		
		//System.setProperty("webdriver.chrome.driver", readconfig.getDriverPath());
		
		//Automatic chromedriver downloader with Maven Dependency WebDriver Manager
		WebDriverManager.chromedriver().setup();
		
		//in compnanies for firewall
		//WebDriverManager.chromedriver().proxy("localhost:8080").setup();
	 driver = new ChromeDriver();
		System.out.println("Launching Chrome Browser");
		}
	


	@AfterClass(enabled = false)
public void teardown() {
		driver.quit();
		System.out.println("Browser Closed");
	}

}






/***
public void setup() {
	
	
	System.setProperty("webdriver.chrome.driver", readconfig.getDriverPath());
	driver = new ChromeDriver();
	System.out.println("Launching Chrome Browser");
	driver.manage().window().maximize();
			
}
***/


	/***
	@Parameters("browser")
	
	public void setup(String browser) {
		
		if(browser.equalsIgnoreCase("chrome")) {
		
		System.setProperty("webdriver.chrome.driver", readconfig.getDriverPath());
		driver = new ChromeDriver();
		System.out.println("Launching Chrome Browser");
		}
		
		else if (browser.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", readconfig.getDriverEdgePath());
			driver = new EdgeDriver();
			System.out.println("Launching Edge Browser");
			}
		else {
			System.out.println("Please Check the Drivers");
			
		}
		
				
	}
	
	***/
	
	
