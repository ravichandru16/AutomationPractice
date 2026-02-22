package com.automationPractice.BaseClasses;

import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.automationPractice.Pom.LoginModule;
import com.automationPractice.utility.DBUtility;
import com.automationPractice.utility.FileUtility;
import com.automationPractice.utility.JavaUtility;

public class BaseClass {

	public WebDriver driver;
	JavaUtility jLib=new JavaUtility();
	FileUtility fLib= new FileUtility();
	DBUtility db= new DBUtility();
	//LoginModule log= new LoginModule(driver);
	public static ThreadLocal<WebDriver> wdriver= new ThreadLocal<WebDriver>();
	
	
	@BeforeSuite
	public void connectToDB() throws SQLException
	{
		db.createReagisterDB();
		System.out.println("------DB Connected--------");
	}
	
	@BeforeTest
	public void launchBrowser() throws IOException
	{
		String BROWSER=fLib.getDatafromProperty("browser");
		String URL=fLib.getDatafromProperty("baseurl");
		
		if(BROWSER.equalsIgnoreCase("chrome"))
		{
			ChromeOptions ch= new ChromeOptions();
		
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("autofill.profile_enabled", false);

			ch.setExperimentalOption("prefs", prefs);

			driver = new ChromeDriver(ch);

		
		}
		
		else if(BROWSER.equalsIgnoreCase("firefox"))
			driver=new FirefoxDriver();
		
		else if(BROWSER.equalsIgnoreCase("egde"))
			driver=new EdgeDriver();
		
		System.out.println(URL);
		driver.get(URL);
		driver.manage().window().maximize();
		wdriver.set(driver);
	}
	
	@BeforeMethod
	public void loginApplication()
	{
		
	}
	
	@AfterMethod
	public void logoutApplication()
	{
		
	}
	
	@AfterTest
	public void quitBrowser()
	{
		driver.quit();
	}
	
	@AfterSuite
	public void discoonectDB() throws SQLException
	{
		db.disconnectDB();
		System.out.println("-----DB Disconnected-------");
	}
}
