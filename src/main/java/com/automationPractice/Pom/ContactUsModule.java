package com.automationPractice.Pom;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ContactUsModule {

	@FindBy(xpath="//input[@name='name']")
	private WebElement name;
	@FindBy(xpath="//input[@name='email']")
	private WebElement email;
	@FindBy(xpath="//input[@name='subject']")
	private WebElement subject;
	@FindBy(xpath="//textarea[@name='message']")
	private WebElement msgbox;
	
	@FindBy(xpath="//input[@name='upload_file']")
	private WebElement uploadfile;
	@FindBy(xpath="//input[@name='submit']")
	private WebElement submit;
	
	@FindBy(xpath="//a[.=' Home']")
	private WebElement homebtn;

	public ContactUsModule(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getName() {
		return name;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getSubject() {
		return subject;
	}

	public WebElement getMsgbox() {
		return msgbox;
	}

	public WebElement getUploadfile() {
		return uploadfile;
	}

	public WebElement getSubmit() {
		return submit;
	}

	public void setName(WebElement name) {
		this.name = name;
	}

	public void setEmail(WebElement email) {
		this.email = email;
	}

	public void setSubject(WebElement subject) {
		this.subject = subject;
	}

	public void setMsgbox(WebElement msgbox) {
		this.msgbox = msgbox;
	}

	public void setUploadfile(WebElement uploadfile) {
		this.uploadfile = uploadfile;
	}

	public void setSubmit(WebElement submit) {
		this.submit = submit;
	}
	
	public WebElement getHomebtn() {
		return homebtn;
	}

	public void setHomebtn(WebElement homebtn) {
		this.homebtn = homebtn;
	}

	///we should handle popup after clicking submit
	
	public void contactUsForm(WebDriver driver,String Name,String Email,String Subject,String Msg,String Filepath)
	{
		driver.findElement(By.xpath("//a[@href='/contact_us']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		
		name.sendKeys(Name);
		email.sendKeys(Email);
		subject.sendKeys(Subject);
		msgbox.sendKeys(Msg);
		uploadfile.sendKeys(Filepath);
		submit.click();
		driver.switchTo().alert().accept();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		assertTrue(driver.findElement(By.xpath("//div[@class='status alert alert-success']")).isDisplayed(), "Success! Your details have been submitted successfully is not visible");
		System.out.println("Success! Your details have been submitted successfully is visible");
		
		
		homebtn.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		assertTrue(driver.getTitle().equalsIgnoreCase("Automation Excercise"), "Home page is not displayed");
		System.out.println("Home page is displayed");
	}
}
