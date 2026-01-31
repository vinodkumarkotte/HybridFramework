package testCases;

import java.io.IOException;

import org.testng.annotations.Test;

import pageObjects.W3TeachersPage;

public class W3TeachersTest extends W3LoginTest {
	
	@Test
	
	public void TeacherTest() throws IOException, InterruptedException {
		
		W3LoginTest tcLogin = new W3LoginTest();
		tcLogin.LoginTest();
		
		//ParentWindow();
		
		W3TeachersPage teach = new W3TeachersPage(driver);
		teach.clickTeachers();
		
		//ChildWindow();
		
	}

}
