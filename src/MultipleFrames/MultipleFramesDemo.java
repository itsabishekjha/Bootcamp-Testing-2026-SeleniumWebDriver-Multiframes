package MultipleFrames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class MultipleFramesDemo {
	public WebDriver driver;
	@Test
	public void Frames () {
		driver = Helper.startBrowser("GC");
		driver.navigate().to("file:///D:/multipleFrames/iframes.html");
		Reusability.capturedScreenshot(driver, "1. Launch Application");

		
		int framesNumber = driver.findElements(By.tagName("iframe")).size();
		System.out.println("Number of frames: " + framesNumber);
		
		driver.switchTo().frame("EasyCalculation");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys("9740673180");
		driver.findElement(By.id("log_password")).sendKeys("raghuBN@123");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Reusability.capturedScreenshot(driver, "2. Launch Application");
		
		driver.navigate().to("file:///D:/multipleFrames/iframes.html");
		driver.findElement(By.xpath("/html/body/a")).click();
		
		driver.navigate().to("https://www.selenium.dev/");
		driver.findElement(By.xpath("//*[@id=\"main_navbar\"]/ul/li[3]/a/span")).click();
		driver.navigate().to("file:///D:/multipleFrames/iframes.html");

		
		driver.switchTo().frame("Swag Labs");
		driver.navigate().to("https://www.saucedemo.com/");
		driver.findElement(By.xpath("/html/body")).click();
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		Reusability.capturedScreenshot(driver, "3. Close Application");
		driver.quit();
		
}
}