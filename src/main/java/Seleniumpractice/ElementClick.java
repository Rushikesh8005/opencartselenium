package Seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementClick {
	public static WebDriver driver;
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	
		driver.findElement(By.name("agree....")).click();
		
		driver.findElement(By.linkText("Forgotten Passwords")).click();
		
		
		
		
	

	}

}
