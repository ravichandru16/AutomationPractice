package com.automationPractice.Pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginModule {

	@FindBy(xpath="//a[@href='/login']")
	private WebElement signlogin;
	@FindBy(xpath="//form[@action='/login']//input[@name='email']")
	private WebElement email;
	
	@FindBy(xpath="//input[@name='password']")
	private WebElement password;
	
	@FindBy(xpath="//button[.='Login']")
	private WebElement logintbn;
	
	@FindBy(xpath="//a[contains(.,' Logged in as ')]")
	private WebElement logged;
	
	@FindBy(xpath="//a[@href='/delete_account']")
	private WebElement deleteacc;
	
	@FindBy(xpath="//h2[contains(.,'ACCOUNT DELETED!')]")
	private WebElement deletemsg;
	
	@FindBy(xpath="//a[@href='/logout']")
	private WebElement logoutbtn;
	
	@FindBy(xpath="//p[.='Your email or password is incorrect!']")
	private WebElement errormsg;
	
	public LoginModule(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	public WebElement getSignlogin() {
		return signlogin;
	}


	public void setSignlogin(WebElement signlogin) {
		this.signlogin = signlogin;
	}


	public WebElement getLogoutbtn() {
		return logoutbtn;
	}

	public void setLogoutbtn(WebElement logoutbtn) {
		this.logoutbtn = logoutbtn;
	}

	public WebElement getErrormsg() {
		return errormsg;
	}

	public void setErrormsg(WebElement errormsg) {
		this.errormsg = errormsg;
	}

	public WebElement getEmail() {
		return email;
	}

	public void setEmail(WebElement email) {
		this.email = email;
	}

	public WebElement getPassword() {
		return password;
	}

	public void setPassword(WebElement password) {
		this.password = password;
	}

	public WebElement getLogintbn() {
		return logintbn;
	}

	public void setLogintbn(WebElement logintbn) {
		this.logintbn = logintbn;
	}

	public WebElement getLogged() {
		return logged;
	}

	public void setLogged(WebElement logged) {
		this.logged = logged;
	}

	public WebElement getDeleteacc() {
		return deleteacc;
	}

	public void setDeleteacc(WebElement deleteacc) {
		this.deleteacc = deleteacc;
	}

	public WebElement getDeletemsg() {
		return deletemsg;
	}

	public void setDeletemsg(WebElement deletemsg) {
		this.deletemsg = deletemsg;
	}
	
	
	public void loginToAccount(WebDriver driver,String Email,String Password)
	{
		signlogin.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		email.sendKeys(Email);
		password.sendKeys(Password);
		logintbn.click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		Assert.assertTrue(logged.isDisplayed(),"Logged in as username not is visible" );
		System.out.println("Logged in as "+Email+" is visible");
		deleteacc.click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		Assert.assertTrue(deletemsg.isDisplayed(), "ACCOUNT DELETED!' is not visible");
		System.out.println("ACCOUNT DELETED!' is visible");
	}
	
	public void loginToAccountIncorrect(WebDriver driver,String Email,String Password)
	{
		signlogin.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		email.sendKeys(Email);
		password.sendKeys(Password);
		logintbn.click();
		
		Assert.assertTrue(errormsg.isDisplayed(), "Your email or password is incorrect! is not visible");
		System.out.println("Your email or password is incorrect! is visible");
	}
	
	public void logoutApplication(WebDriver driver,String Email,String Password)
	{
		signlogin.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		email.sendKeys(Email);
		password.sendKeys(Password);
		logintbn.click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		Assert.assertTrue(logged.isDisplayed(),"Logged in as username not is visible" );
		System.out.println(logged.getText()+" is visible");
		
		logoutbtn.click();
		Assert.assertTrue(logintbn.isDisplayed(), "Login to your account is not visible");
		System.out.println("Login to your account is visible");
	}
	
}
