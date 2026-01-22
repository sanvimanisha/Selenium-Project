package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Seleniumfirstprog {

	//URL
	// Step1- declare mm to execute class- IDE
	
	public static void main(String args[]) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\HP\\OneDrive\\Desktop\\Automation with java\\Setup\\chromedriverseleniumfile\\chromedriver-win64\\chromedriver.exe");

				
		
		//create object of chrome driver
		//launch the browser
		WebDriver driver = new ChromeDriver(); 
		 //WebDriver driver = new EdgeDriver(options);// no need for System.setProperty()
        
		//time duration for maximize window
		//Thread.sleep(3000);
		
		//maximize the driver
		 driver.manage().window().maximize();
		 
		//time duration for minimize window
		 //Thread.sleep(3000); 
		 
		//minimize the driver
		// driver.manage().window().minimize();
		 
		 //Delete all cookies
		 driver.manage().deleteAllCookies();
		   
		 driver.get("https://gisuat.mp.gov.in/parakhweb/");

	}
		
	
}
