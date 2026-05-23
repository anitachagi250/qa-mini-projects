package Test;

import java.time.Duration;

import org.openqa.selenium.By;
//import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class hello {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
		driver.manage().window().maximize();
		
		driver.get("https://admin-demo.nopcommerce.com/login?returnUrl=%2Fadmin%2F");
		driver.findElement(By.id("Email")).sendKeys("admin@yourstore.com");
		
		driver.findElement(By.id("Password")).sendKeys("admin");
		
		//String title = driver.getTitle();
		
		 
		//TakesScreenshot ts = (TakesScreenshot) driver;
		
		//FileUtils fs= ts.getScreenshotAs("")
		
		//System.out.println(title);
		//driver.close();
	}

}
