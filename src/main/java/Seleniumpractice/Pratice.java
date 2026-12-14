package Seleniumpractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Pratice {

	private WebDriver driver;

	public WebDriver initDriver(String browsername){
		
		System.out.println("browsername" + browsername);
		switch (browsername.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
		break;
		case "edge":
			driver = new EdgeDriver();
		break;
		
		default:System.out.println("plz enter valid browser" + browsername);
		throw new BrowserException("Inavlid browser");
		}
		return driver;
	}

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

		 
		 
		 
		 