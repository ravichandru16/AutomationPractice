package com.automationPractice.BusinessLogics;

import org.openqa.selenium.WebDriver;

import com.automationPractice.Pom.Register;

public class RegisterBusinessLogics {
	
		Register reg;
		
	public void RegisterObject(WebDriver driver)
	{
		Register reg= new Register(driver);
//		return reg;
	}
	public void signup()
	{
		
	}
}
