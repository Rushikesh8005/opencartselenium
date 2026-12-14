package Seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Logintest {
	
	private WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {

//		Browserutil dr = new Browserutil();
//		WebDriver driver = dr.initDriver("chrome");
//		
//		dr.enterURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
//	
//		By emailId = By.id("input-email");
//		By Password = By.id("input-password");
//		
//		Elementutil Elm = new Elementutil(driver);
//		Elm.dosendkeys(emailId,"rushi@gmail.com");
//		Elm.dosendkeys(Password,"Rushi@123");
//		
//		Thread.sleep(5000);	
//		dr.quitBrowser();

		Pratice pr = new Pratice();
		WebDriver driver = pr.initDriver("chrome");

		pr.enterURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By emailId = By.id("input-email");
		By Password = By.id("input-password");
		Elementutil Elm = new Elementutil(driver);
		Elm.dosendkeys(emailId, "rushi@gmail.com");
		Elm.dosendkeys(Password, "Rushi@123");

		Thread.sleep(5000);
		pr.quitBrowser();

	}

}
