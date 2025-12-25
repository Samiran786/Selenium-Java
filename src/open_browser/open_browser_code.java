package open_browser;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class open_browser_code {
		public static void main(String [] args) {
			//ChromeDriver driver = new ChromeDriver();

			// Automatically handles driver download and setup
			//WebDriverManager.chromedriver().setup();
			// Manually handles the driver by telling where downloaded chromedriver is
			//System.setProperty("webdriver.chrome.driver","/User/samibane/Downloads/chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.get("https://rahulshettyacademy.com/");
			String title =  driver.getTitle();
			String currentUrl  = driver.getCurrentUrl();
			System.out.println("Title :"+title +" and Current Url: "+currentUrl);
			//driver.close();
			driver.quit();
		}
}
