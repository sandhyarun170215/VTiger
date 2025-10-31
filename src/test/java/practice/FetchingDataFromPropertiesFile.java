package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class FetchingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException  {
		
		//FileInputStream fis = new FileInputStream("C:\\Users\\GFGC\\Desktop\\SELENIUM PART3\\TestData.properties");
		//Properties prop = new Properties();
		//prop.load(fis);
		//String value = prop.getProperty("url");
		////System.out.println(value);
		//WebDriver driver = new ChromeDriver();
		//driver.get(value);
		//String value1 = prop.getProperty("emailid");
		//System.out.println(value1);
		
		PropertiesUtility putil = new PropertiesUtility();
		String URL = putil.getDataFromPropertiesFile("url");
		WebDriver driver = new ChromeDriver();
		driver.get(URL);
		String UN = putil.getDataFromPropertiesFile("username");
		System.out.println(UN);
		
	}

}
