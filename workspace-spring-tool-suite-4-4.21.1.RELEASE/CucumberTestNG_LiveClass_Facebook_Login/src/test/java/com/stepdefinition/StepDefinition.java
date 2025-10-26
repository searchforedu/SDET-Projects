package com.stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDefinition {
	
	WebDriver driver;
 @Given("user open the browser and enters url")
 public void user_open_the_browser() {
	 WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/login/"); 
		driver.manage().window().maximize();
 }
 
 @And("textbox should be enabled")
 public void check_Login_Field_is_Open() {
	 driver.findElement(By.id("email")).isEnabled();
 }
 @When("user enters text in emailId,Password")
 public void enter_The_UsenameAnd_Pass() throws InterruptedException {
	 driver.findElement(By.id("email")).sendKeys("kumarhariom281@gmail.com");
	 Thread.sleep(2000);
	 driver.findElement(By.id("pass")).sendKeys("Hariom1432@");
	 Thread.sleep(2000);
	// driver.findElement(By.id("loginbutton")).click();
 }
 @And("user clicks on Login button")
    public void clickOn_Login() throws InterruptedException {
	 driver.findElement(By.id("loginbutton")).click();
	 Thread.sleep(5000);
	 
 }
 @And("close the browser")
 public void close() {
	 driver.close();
 
	 
 }
}
