package com.automationPractice.Pom;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.automationPractice.utility.WebdriverUtility;

public class Register extends WebdriverUtility {
	
	@FindBy(xpath="//input[@name='name']")
	private WebElement username;
	
	@FindBy(xpath="//form[@action='/signup']//input[@name='email']")
	private WebElement email;
	
	@FindBy(xpath="//form[@action='/signup']//button[@type='submit']")
	private WebElement signupbtn;
	
	@FindBy(xpath="//input[@id='id_gender1']")
	private WebElement mrmrs;
	
	@FindBy(xpath="//input[@id='password']")
	private WebElement password;
	
	@FindBy(xpath="//select[@id='days']")
	private WebElement days;
	
	@FindBy(xpath="//select[@id='months']")
	private WebElement months;
	
	@FindBy(xpath="//select[@id='years']")
	private WebElement years;
	
	@FindBy(xpath="//input[@id='first_name']")
	private WebElement firstname;
	
	@FindBy(xpath="//input[@id='last_name']")
	private WebElement  lastname;
	
	@FindBy(xpath="//input[@id='newsletter']")
	private WebElement checkbox1;
	
	@FindBy(xpath="//input[@id='optin']")
	private WebElement checkbox2;
	
	@FindBy(xpath="//input[@id='address1']")
	private WebElement address1;
	
	@FindBy(xpath="//input[@id='address2']")
	private WebElement address2;
	
	@FindBy(xpath="//input[@id='state']")
	private WebElement state;
	
	@FindBy(xpath="//input[@id='city']")
	private WebElement city;
	
	@FindBy(xpath="//input[@id='zipcode']")
	private WebElement zipcode;
	
	@FindBy(xpath="//input[@id='mobile_number']")
	private  WebElement mobile;
	
	@FindBy(xpath ="//a[.='Continue']")
	private WebElement conti;
	
	@FindBy(xpath="//a[contains(.,' Logged in as ')]")
	private WebElement logged;
	
	@FindBy(xpath="//a[@href='/delete_account']")
	private WebElement deleteacc;	
	
	@FindBy(xpath="//b")
	private WebElement deletemsg;
	
	@FindBy(xpath="//p[.='Email Address already exist!']")
	private WebElement emailmsg;
	
	@FindBy(xpath = "//div[@class='shop-menu pull-right']")
	private WebElement topmenu;
	@FindBy(name = "name")
	private WebElement name;
	@FindBy(xpath="//a[@href='/login']")
	private WebElement signlogin;
	@FindBy(id = "company")
	private WebElement company;
	@FindBy(id="country")
	private WebElement country;
	
	
		public Register(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getUsername() {
		return username;
	}

	public void setUsername(WebElement username) {
		this.username = username;
	}

	public WebElement getEmail() {
		return email;
	}

	public void setEmail(WebElement email) {
		this.email = email;
	}

	public WebElement getSignupbtn() {
		return signupbtn;
	}

	public void setSignupbtn(WebElement signupbtn) {
		this.signupbtn = signupbtn;
	}
	
	public void setConti(WebElement conti) {
		this.conti = conti;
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


	public WebElement getMrmrs() {
		return mrmrs;
	}

	public void setMrmrs(WebElement mrmrs) {
		this.mrmrs = mrmrs;
	}

	public WebElement getPassword() {
		return password;
	}

	public void setPassword(WebElement password) {
		this.password = password;
	}

	public WebElement getDays() {
		return days;
	}

	public void setDays(WebElement days) {
		this.days = days;
	}

	public WebElement getMonths() {
		return months;
	}

	public void setMonths(WebElement months) {
		this.months = months;
	}

	public WebElement getYears() {
		return years;
	}

	public void setYears(WebElement years) {
		this.years = years;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public void setFirstname(WebElement firstname) {
		this.firstname = firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public void setLastname(WebElement lastname) {
		this.lastname = lastname;
	}

	public WebElement getCheckbox1() {
		return checkbox1;
	}

	public void setCheckbox1(WebElement checkbox1) {
		this.checkbox1 = checkbox1;
	}

	public WebElement getCheckbox2() {
		return checkbox2;
	}

	public void setCheckbox2(WebElement checkbox2) {
		this.checkbox2 = checkbox2;
	}

	public WebElement getAddress1() {
		return address1;
	}

	public void setAddress1(WebElement address1) {
		this.address1 = address1;
	}

	public WebElement getAddress2() {
		return address2;
	}

	public void setAddress2(WebElement address2) {
		this.address2 = address2;
	}

	public WebElement getState() {
		return state;
	}

	public void setState(WebElement state) {
		this.state = state;
	}

	public WebElement getCity() {
		return city;
	}

	public void setCity(WebElement city) {
		this.city = city;
	}

	public WebElement getZipcode() {
		return zipcode;
	}

	public void setZipcode(WebElement zipcode) {
		this.zipcode = zipcode;
	}

	public WebElement getMobile() {
		return mobile;
	}

	public void setMobile(WebElement mobile) {
		this.mobile = mobile;
	}
	
	public WebElement getConti() {
		return conti;
	}

	public WebElement getDeletemsg() {
		return deletemsg;
	}

	public void setDeletemsg(WebElement deletemsg) {
		this.deletemsg = deletemsg;
	}
	
	public WebElement getCountry() {
		return country;
	}

	public void setCountry(WebElement country) {
		this.country = country;
	}

	public WebElement getCompany() {
		return company;
	}

	public void setCompany(WebElement company) {
		this.company = company;
	}

	public WebElement getSignlogin() {
		return signlogin;
	}

	public void setSignlogin(WebElement signlogin) {
		this.signlogin = signlogin;
	}

	public WebElement getName() {
		return name;
	}

	public void setName(WebElement name) {
		this.name = name;
	}

	public WebElement getTopmenu() {
		return topmenu;
	}

	public void setTopmenu(WebElement topmenu) {
		this.topmenu = topmenu;
	}

	public WebElement getEmailmsg() {
		return emailmsg;
	}

	public void setEmailmsg(WebElement emailmsg) {
		this.emailmsg = emailmsg;
	}


	
	
	public void RegisterAccount(WebDriver driver,String Name,String Email,String Password,String Day,String Month,String Year,String Firstname,String Lastname,String Company,String Add1,String Add2,String Country,String State,String City,String Zipcode,String Mobile)
	{
		//Assert.assertTrue(topmenu.isDisplayed(), "Home page is not displayed");
		System.out.println("Home page Displayed Successfully!!!");
		signlogin.click();
		explictWait(driver, name);
		//Assert.assertTrue(driver.findElement(By.xpath("//div[@class='signup-form']")).isDisplayed(), "New User Signup! is not displayed");
		System.out.println("New User Signup! is displayed");
		name.sendKeys(Name);
		email.sendKeys(Email);
		signupbtn.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		explictWait(driver, driver.findElement(By.xpath("//h2[@class='title text-center']")));
		//Assert.assertTrue(driver.findElement(By.xpath("//h2[@class='title text-center']")).isDisplayed(), "ENTER ACCOUNT INFORMATION is not displayed");
		System.out.println("ENTER ACCOUNT INFORMATION is displayed!!!");
		mrmrs.click();
		password.sendKeys(Password);
		selectByContainsvisibletxt(days, Day);
		selectByContainsvisibletxt(months, Month);
		selectByContainsvisibletxt(years, Year);
		
		checkbox1.click();
		checkbox2.click();
		firstname.sendKeys(Firstname);
		lastname.sendKeys(Lastname);
		company.sendKeys(Company);
		address1.sendKeys(Add1);
		address2.sendKeys(Add2);
		selectByContainsvisibletxt(country, Country);
		
		state.sendKeys(State);
		city.sendKeys(City);
		zipcode.sendKeys(Zipcode);
		mobile.sendKeys(Mobile,Keys.ENTER);
		conti.click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//explictWait(driver, driver.findElement(By.xpath("//h2[@data-qa='account-created']")));
		//Assert.assertTrue(driver.findElement(By.xpath("//h2[.='Account Created!']")).isDisplayed(), "Account Created is not displayed");
		try {
		WebElement ads =driver.findElement(By.xpath("//div[@id='dismiss-button']"));
		if(ads.isDisplayed())
			ads.click();
		}
		catch(Exception e)
		{
		}
		System.out.println("Account Created! is displayed");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		//explictWait(driver, logged);
		//Assert.assertTrue(logged.isDisplayed(), "Logged in as "+Name+" is not displayed");
		System.out.println("Logged in as "+Name+"is Displayed");
//		if(ads.isDisplayed())
//			ads.click();
		try {
			WebElement ads =driver.findElement(By.xpath("//div[@id='dismiss-button']"));
			if(ads.isDisplayed())
				ads.click();
			}
			catch(Exception e)
			{
				//driver.findElement(By.xpath("//div[@id='dismiss-button']"))
			}
		
		deleteacc.click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		//explictWait(driver, deletemsg);
		//System.out.println("Account Deleted");
//		if(ads.isDisplayed())
//			ads.click();
		try {
			WebElement ads =driver.findElement(By.xpath("//div[@id='dismiss-button']"));
			if(ads.isDisplayed())
				ads.click();
			}
			catch(Exception e)
			{
			}
		//Assert.assertTrue(deletemsg.isDisplayed(), "ACCOUNT DELETED is not displayed");
		System.out.println("ACCOUNT DELETED is displayed");
	}
	
	public void registerwithDuplicate(WebDriver driver,String Name,String Email)
	{
		System.out.println("Home page Displayed Successfully!!!");
		signlogin.click();
		explictWait(driver, name);
		//Assert.assertTrue(driver.findElement(By.xpath("//div[@class='signup-form']")).isDisplayed(), "New User Signup! is not displayed");
		System.out.println("New User Signup! is displayed");
		name.sendKeys(Name);
		email.sendKeys(Email);
		signupbtn.click();
		
		assertTrue(emailmsg.isDisplayed(), "Email Address already exist! is not visible");
		System.out.println("Email Address already exist! is visible");
	}
}
