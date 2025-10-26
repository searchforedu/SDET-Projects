package com.opencart_Step_Defination_Or_TestcaseBDD;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class implimentation_Tescases {

	WebDriver driver;
	@Given ("user open the browser and enters url")
	public void enter_the_url() {
		WebDriverManager.chromedriver().setup();
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.opencart.com/");
	}
	@And("the user is navigate to the registration page")
	public void User_navigate_to_registration() throws InterruptedException {
		//driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("(//i[@class='fa-solid fa-caret-down'])[2]")).click();
		Thread.sleep(3000);
	    driver.findElement(By.linkText("Register")).click();
		Thread.sleep(3000);
	}
	@When("the user enters a valid first name,last name,email address,telephone number,valid passwords")
	public void enter_the_valid_credentials() throws InterruptedException {
		driver.findElement(By.id("input-firstname")).sendKeys("Harry");
		Thread.sleep(2000);
		driver.findElement(By.id("input-lastname")).sendKeys("Poter");
		Thread.sleep(2000);
		driver.findElement(By.id("input-email")).sendKeys("harry1432@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("input-password")).sendKeys("Harry1432@");
		Thread.sleep(2000);
		
	}
	@And("the user conforms news letter subscription conformation")
	public void newsletterconformation() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor)driver; 
		Thread.sleep(10000);
		js.executeScript("window.scrollBy(0, 3000)");
		Thread.sleep(5000);
		
		driver.findElement(By.id("input-newsletter-yes")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		
	}
	@And("the user agrees to the privacy policy")
	public void click_on_privacy_and_policy() throws InterruptedException {
		driver.findElement(By.xpath("(//input[@class='form-check-input'])[3]")).click();
		Thread.sleep(2000);
		
	}
	@And("the user clicks on the continue button")
	public void click_On_Submit() throws InterruptedException {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
	}
	@Then("the user should see continue btn")
	public void see_Continue_btn() {
		
	}
}
