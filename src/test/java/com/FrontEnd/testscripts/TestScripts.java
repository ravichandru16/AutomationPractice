package com.FrontEnd.testscripts;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.automationPractice.BaseClasses.BaseClass;
import com.automationPractice.Pom.ContactUsModule;
import com.automationPractice.Pom.LoginModule;
import com.automationPractice.Pom.Register;
import com.automationPractice.utility.FileUtility;
import com.automationPractice.utility.JavaUtility;

public class TestScripts extends BaseClass{

	JavaUtility jLib= new JavaUtility();
	@Test
	public void RegisterAc()
	{
		Register log= new Register(driver);
		log.RegisterAccount(driver, "RAJA", "poker"+jLib.getRandomNum(500)+"@gmail.com", "nullpassword", "12", "May", "2002", "Raju", "bhai", "King of Kotha", "Kochi", "Kochi", "India", "Karnataka", "Banglore", "560078","9876543210");
	}
	
	
	@Test
	public void loginToApplication()
	{
		LoginModule lg= new LoginModule(driver);
		lg.loginToAccount(driver, "hii123@gmail.com", "hii123");
	}
	
	@Test
	public void loginWithIncorrect()
	{
		LoginModule lg= new  LoginModule(driver);
		lg.loginToAccountIncorrect(driver, "hii123@gmail.com", "hii123");
	}
	
	@Test
	public void logoutApplication()
	{
		LoginModule lg= new LoginModule(driver);
		lg.logoutApplication(driver, "loop21@gmail.com", "loop21");
	}
	
	@Test
	public void registerExistEmail()
	{
		Register reg= new Register(driver);
		reg.registerwithDuplicate(driver, "Loop", "loop21@gmail.com");
	}
	
	@Test
	public void conactusForm()
	{
		ContactUsModule con= new ContactUsModule(driver);
		con.contactUsForm(driver, "Ronaldo", "cr7@gmail.com", "FIFA world cup", "Real Marid", "C:\\Users\\ravi1\\Ravi\\AutomationPractice\\src\\test\\resources\\11688481.jpg");
	}
	
}
