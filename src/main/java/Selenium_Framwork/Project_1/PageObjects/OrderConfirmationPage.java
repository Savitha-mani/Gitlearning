package Selenium_Framwork.Project_1.PageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium_Framework.Project_1.AbstractComponents.AbstractComponent;

public class OrderConfirmationPage extends AbstractComponent {
	WebDriver driver;
	public OrderConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//tr[@class='ng-star-inserted']")
	List<WebElement> orderids;
	
public List<String> getOrderids() {
	List<String> orderidList=new ArrayList<>();
	for(WebElement orderid: orderids) {
		orderidList.add(orderid.getText());
	}
	return orderidList;
	
}
}
