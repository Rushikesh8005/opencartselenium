package Seleniumpractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementutil {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
driver.get("https://orangehrm.com/contact-sales");

By links = By.tagName("a");
By images = By.tagName("img");
By countryOption = By.xpath("//select[@id='Form_getForm_Country']/option");

int totalLinks = getelementsCount(links);
int totalimages = getelementsCount(images);
int totalcountryOption = getelementsCount(countryOption);

System.out.println(totalLinks);
System.out.println(totalimages);
System.out.println(totalcountryOption);


	}
public static int getelementsCount(By locators) {
	return driver.findElements(locators).size();
	}

public static List<WebElement> getElements(By locators) {
	return driver.findElements(locators);
}



}
