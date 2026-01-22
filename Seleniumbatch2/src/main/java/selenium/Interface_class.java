package selenium;

public interface Interface_class {

	String key1 = "webdriver.chrome.driver";
	String key2 = "webdriver.edge.driver";
	String value1 = "C:\\Users\\HP\\OneDrive\\Desktop\\Automation with java\\Setup\\chromedriverseleniumfile\\chromedriver-win64\\chromedriver.exe";
	String value2 = "C:\\Users\\HP\\OneDrive\\Desktop\\Automation with java\\Setup\\edgedriverseleniumfile\\msedgedriver.exe";
	String url1 = "https://gisuat.mp.gov.in/parakhweb/";
	String url2 = "https://www.flipkart.com/";
	
	
	default void welcomeInSelenium() {
		System.out.println("Welcome in the world of selenium driver :");
		
	
	}
	void launchChromeBrowser();
	void launchEdgeBrowser();
	
	public static void TnxSelenium() {
		
		
		System.out.println("Thank you for using selenium web driver:");
	}
	
	
	
	
}
