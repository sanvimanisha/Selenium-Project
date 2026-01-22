package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Implemantation_Class implements Interface_class {
	static WebDriver d;
	

	
	
    public void launchChromeBrowser() {
	System.setProperty(key1, value1);
	d = new ChromeDriver();
	d.manage().window().maximize();
	d.manage().deleteAllCookies();
	d.get(url1);
}

   public void launchEdgeBrowser() {
	   System.setProperty(key2, value2);
		d = new EdgeDriver();
		d.manage().window().maximize();
		d.manage().deleteAllCookies();
		d.get(url2);
	  
}
   public static void main(String[] args) {
	   Implemantation_Class o = new Implemantation_Class();
	   o.launchChromeBrowser();
	   o.launchEdgeBrowser();
	   
		
	}
}