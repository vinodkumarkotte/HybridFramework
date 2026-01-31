package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {
	
	Properties pro;
	
	public ReadConfig() {
		File src = new File("./Configuration/config.properties");
		 
		try {
			FileInputStream fis = new FileInputStream(src);
			pro = new Properties();
			pro.load(fis);
			
		}
			catch (Exception e) {
			// TODO: handle exception
			System.out.println("Exception is : "+e.getMessage());
		}
	}
	
	public String getW3ScoolsURL() {
		String URL=pro.getProperty("+");
		return URL;
		
	}
	
	public String getusername() {
		String username=pro.getProperty("username");
		return username;
		
	}
	public String getpassword() {
		String password=pro.getProperty("password");
		return password;
		
	}
	public String getDriverPath() {
		String DriverPath=pro.getProperty("chromepath");
		return DriverPath;
		
	}
	
	public String getCRMurl() {
		String URL=pro.getProperty("CRMurl");
		return URL;
		
	}
	
	/*** Same for W3Schools creds
	public String getCRMname() {
		String username=pro.getProperty("CRMusername");
		return username;
		
	}
	public String getCRMpassword() {
		String password=pro.getProperty("CRMpassword");
		return password;
		
	}
	***/
		
	public String getDriverEdgePath() {
		String DriverEdgePath=pro.getProperty("edgepath");
		return DriverEdgePath;
	}




}
