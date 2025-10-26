
package stepdefinition;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	import io.cucumber.java.en.And;
	import io.cucumber.java.en.Given;
	import io.cucumber.java.en.Then;
	import io.cucumber.java.en.When;
	import io.github.bonigarcia.wdm.WebDriverManager;

	public class Steps {
		WebDriver driver;
		@Given("user opens a chrome browser and enters a url")
		public void user_opens_a_chrome_browser_and_enters_a_url() {
		    
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.get("https://v1.training-support.net/selenium/simple-form");
		}

		@When("user enters values of firstname, lastname, Email, contact number, message")
		public void user_enters_values_of_firstname_lastname_email_contact_number_message() {
		   driver.findElement(By.id("firstName")).sendKeys("Hariom");
		   driver.findElement(By.id("lastName")).sendKeys("Kumar");
		   driver.findElement(By.id("email")).sendKeys("kumarhariom2800@gmai.com");
		   driver.findElement(By.id("number")).sendKeys("9876543210");
	       driver.findElement(By.xpath("//textarea")).sendKeys("Hello world !...");
		}
		

		@And("user clicks on submit button")
		public void user_clicks_on_submit_button() {
			driver.findElement(By.xpath("//input[@value = 'submit']")).click();
		    
		}

		@Then("A pop up alert message should be displayed")
		public void a_pop_up_alert_message_should_be_displayed() {
			System.out.println("Alert message should be Displayed...");
		    
		}

}
