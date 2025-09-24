package Selenium_Framwork.Project_1.PageObjects;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import Selenium_Framework.Project_1.AbstractComponents.AbstractComponent;

public class PlaceOrderPage extends AbstractComponent {
	WebDriver driver;
	Logger log= Logger.getLogger(PlaceOrderPage.class);
	
	public PlaceOrderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);

	}
	@FindBy(xpath="//select[position()=1]")
	WebElement month;
	@FindBy(xpath="//select[position()=2]")
	WebElement date;

	WebElement cvvcode;
	@FindBy(css="input[placeholder*='Select Country']")
	WebElement selectcountry;
	By taresult=By.cssSelector(".ta-results");
	@FindBy(xpath="//section[@class='ta-results list-group ng-star-inserted']//button//span")
	List<WebElement>countries;
	@FindBy(xpath="//a[normalize-space()='Place Order']")
	WebElement Placeorder;
	By creditcardLocator = By.xpath("//div[text()='Credit Card Number ']");
	By cvvLocator=By.xpath("//div[contains(text(),'CVV Code')]");
	
	public void userInfo(String creditcardno,String month1,String date1,String cvv1,String country1) {
		log.info("Entering credit card information");
		WebElement creditcardnumber=driver.findElement(with(By.tagName("input")).below(creditcardLocator));
		creditcardnumber.clear();
		creditcardnumber.sendKeys(creditcardno);
		log.info("Entering expiry");
		Select select= new Select(month);
		select.selectByVisibleText(month1);
		Select select1= new Select(date);
		select1.selectByVisibleText(date1);
		cvvcode=driver.findElement(with(By.tagName("input")).below(cvvLocator));
		cvvcode.sendKeys(cvv1);
		selectcountry.sendKeys(country1);
		waitForElementToVisible(taresult);
		for(WebElement country :countries) {
			if(country.getText().trim().equalsIgnoreCase("India")) {
			System.out.println(country.getText().trim());
			waitForelementToBeClickable(country);
			country.click();
			break;
			}
		}
	}
	public void placeorder() {
		Placeorder.click();
	}
}
