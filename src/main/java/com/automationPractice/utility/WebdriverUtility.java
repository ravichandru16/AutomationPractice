package com.automationPractice.utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility {

	public Select Selectobj(WebElement ele)
	{
		Select sc=new Select(ele);
		return sc;
	}
	
	public void selectByContainsvisibletxt(WebElement ele,String text)
	{
		Selectobj(ele).selectByContainsVisibleText(text);
	}
	
	
	public void  explictWait(WebDriver driver,WebElement ele)
	{
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
}
