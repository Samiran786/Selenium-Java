package open_browser;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/* 	We are going to - 
 * i) Open a browser and navigate to "https://rahulshettyacademy.com/locatorspractice/" page
 * ii) We will find out element for username By ID and give input
 * iii) We will find out element for password By Name and give input (Wrong password)
 * iv) We will find out element for submit button By classNAme and click
 * v) We will find out the element for error message by By css Selector
 * vi)  We will write implicite wait code for 5 sec which will be global (for all steps) 
 * for this class
 * */
public class locators_Intro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("Samiran");
		driver.findElement(By.name("inputPassword")).sendKeys("ABC456");
		driver.findElement(By.className("signInBtn")).click();
		
		String errorText = driver.findElement(By.cssSelector("p.error")).getText();
		System.out.print(errorText);

	}

}
