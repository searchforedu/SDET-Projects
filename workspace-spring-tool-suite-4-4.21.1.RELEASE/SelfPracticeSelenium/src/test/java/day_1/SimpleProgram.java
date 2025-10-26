package day_1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SimpleProgram {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/login");
		
		driver.findElement(By.id("username")).sendKeys("Mohit1432@");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("Mohit@134");
		Thread.sleep(2000);
		driver.findElement(By.className("radius")).click();
		Thread.sleep(2000);
		driver.close();
		
		
	}

}
