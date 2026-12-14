package Seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Elementutil {

	private WebDriver driver;

	public Elementutil(WebDriver driver) {
		this.driver = driver;

	}
	public void doclick(By locator) {
		GetElement(locator).click();
	}

	public void dosendkeys(By locator, String value) {
		GetElement(locator).sendKeys(value);
	}

	public WebElement GetElement(By locator) {
		return driver.findElement(locator);

	}
		
		
	}

