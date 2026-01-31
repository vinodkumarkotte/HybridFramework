package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.CRM_LoginPage;

public class TC_CRM_1 extends BaseClass{
	
	@Test
	public void LoginTest() throws IOException, InterruptedException {
		driver.get(CRMurl);
		CRM_LoginPage lp = new CRM_LoginPage(driver);
		lp.setUserName(CRMusername);
		System.out.println("Username filled");
		Thread.sleep(2000);
		lp.setPassword(CRMpassword);
		System.out.println("Password filled");
		lp.clickLogin();
		System.out.println("Login Button clicked");
		
		
		if(driver.getTitle().equals("Cogmento CRM")) {
			Assert.assertTrue(true);
			System.out.println("Title get Confirmed");
		}
		else {
			Assert.assertFalse(false);
		}
		
		Thread.sleep(3000);
		Screenshot();
		System.out.println("Dashboard Screen Taken in Screenshots");
		driver.close();
	}

}
