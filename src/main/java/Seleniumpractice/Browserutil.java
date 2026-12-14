package Seleniumpractice; 

import java.lang.runtime.SwitchBootstraps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Browserutil {

	private WebDriver driver;
	
	/**
	 * This method is use to initilize the driver on the basis of browsername.
	 * @param browsername
	 * @return it return driver
	 */

	public WebDriver initDriver(String browsername) {
		System.out.println("browser name :" + browsername);
		switch (browsername.toLowerCase().trim()) {
		case "chrome...":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		  default:
			  System.out.println("Plz enter valid browser... :" + browsername);
			  throw new BrowserException("Invalid Browser");
		}
		
		return driver;
		
	}
	/**
	 * this is used to enter the Url in the browser
	 * @param url
	 */
	
	public void enterURL(String url) {
		 
		if(url == null) {
			throw new BrowserException("INVALID URL - URL can not null");
		}
		if(url.indexOf("http") !=0) {
			throw new BrowserException("INVALID URL - http or https is missing in url");
		}
		 driver.get(url);
		 
	}
		public String getPageTitle() {
			String Title = driver.getTitle();
			System.out.println("page title:" + Title);
             return Title;
		}
		
		public String getPageUrl( ) {
			String URL = driver.getCurrentUrl();
			System.out.println("page url: " + URL);
			return URL;
		}
		 public void quitBrowser() {
			 driver.quit();
		 }
		 public void closeBrowser( ) {
			 driver.close();
			 
            		
	}
	}


