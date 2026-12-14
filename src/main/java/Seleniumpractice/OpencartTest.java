package Seleniumpractice;

public class OpencartTest {

	public static void main(String[] args) {

		Browserutil dr = new Browserutil();
		dr.initDriver("chrome");
		dr.enterURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		String actTitle = dr.getPageTitle();
		if(actTitle.equals("Account Login")) {
			System.out.println("Title is correct--PASS");
		}
		else {
			System.out.println("Title is not correct-- FAIL");
		}
		String actURL = dr.getPageUrl();
		if(actURL.contains("route=account/login")) {
			System.out.println("Login page is correct--PASS");
		}
		else {
			System.out.println("Login page url is not correct--Fail");
			
			
		
		}
	}

}
