package Selenium_Framwork.Project_1.PageObjects;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class LandingPage {
	WebDriver driver;
	Logger log = Logger.getLogger(LandingPage.class);
	
	public LandingPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="userEmail")
	WebElement Email;

	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement login;
	
	
	public  void Login() {
		log.info("Attempting login with email: " + "yaazhinijagan@gmail.com");
		Email.sendKeys("yaazhinijagan@gmail.com");
		log.debug("Entering password");
		password.sendKeys("Savi@123");
		log.info("Clicking login button");
		login.click();
		
	}
	
	public void gotoUrl() {
		driver.get("https://rahulshettyacademy.com/client");
	}
}
