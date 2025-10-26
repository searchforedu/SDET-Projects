package com.opencart_secenarios;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.opencart_locators.login;
import com.opencart_locators.registration;

import io.github.bonigarcia.wdm.WebDriverManager;

public class tests {
     
	WebDriver driver;
	registration Registration;
	login Login;
	
	@BeforeMethod
	public void Setup() throws IOException {
		//Properties pr = new Properties();
		//FileInputStream fs = new FileInputStream("C:\\Users\\kumar\\Documents\\workspace-spring-tool-suite-4-4.21.1.RELEASE\\opencart_project_pom_revision\\src\\test\\resources\\data.properties");
		//FileInputStream fs = new FileInputStream(System.getProperty("user.dir")+"\\opencart_project_pom_revision\\src\\test\\resources\\data.properties");
		//pr.load(fs);
		WebDriverManager.chromedriver().setup();
		driver.manage().window().maximize();
	    driver = new ChromeDriver();
	    //driver.get("https://demo.opencart.com/index.php?route=common/home&language=en-gb");
	    //driver.get(pr.getProperty("baseURL"));
	    driver.get("https://demo.opencart.com/");
	    Registration = new registration(driver);
	    Login = new login(driver);
	}
	@Test(priority = 0)
	public void test1() throws InterruptedException {
		Registration.myaccount();
		Thread.sleep(2000);
		Registration.clickOnRegister();
		Thread.sleep(2000);
		Registration.inputFirstName();
		Thread.sleep(2000);
		Registration.inputLastname();
		Thread.sleep(2000);
		Registration.imputEmail();
		Thread.sleep(2000);
		Registration.inputPassword();
		Thread.sleep(2000);
		Registration.Click_newsLetter_Yes();
		Thread.sleep(2000);
//		Registration.ClickOn_Newsletter_Subscription_No();
//		Thread.sleep(2000);
		Registration.Check_PrivacyAndSecurity();
		Thread.sleep(2000);
		Registration.Click_On_Submit();
		Thread.sleep(2000);
	}
	@Test(priority = 1)
	public void login_test() throws InterruptedException {
		Login.myaccount();
		Thread.sleep(2000);
		Login.Input_Email_ForLogin();
		Thread.sleep(2000);
		Login.Input_Pass_ForLogin();
		Thread.sleep(2000);
		Login.Click_On_LoginBtn();
		Thread.sleep(2000);
	}
	@AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
