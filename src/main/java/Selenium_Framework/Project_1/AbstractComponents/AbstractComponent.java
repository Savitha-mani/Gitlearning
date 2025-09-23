package Selenium_Framework.Project_1.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent {
	WebDriver driver;
	WebDriverWait wait;
	public AbstractComponent(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		this.wait= new WebDriverWait(driver, Duration.ofSeconds(5));
	}
	public void waitForElementToVisible(By findby) {
	wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
	}
	public void waitForElementToInVisible(By findby) {
	wait.until(ExpectedConditions.invisibilityOfElementLocated(findby));
	}
}
