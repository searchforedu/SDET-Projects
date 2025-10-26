package trialusingchatgpt;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

	public class trial {
	    public static void main(String[] args) {
	        // Set the path to the ChromeDriver executable
	        //System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

	        // Initialize WebDriver
			 WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();

	        // Navigate to the webpage with the dropdown
	        driver.get("https://www.example.com");

	        // Locate the dropdown element by its ID, name, XPath, or CSS selector
	        WebElement dropdownElement = driver.findElement(By.id("dropdown"));

	        // Create a new Select object with the dropdown element
	        Select dropdown = new Select(dropdownElement);

	        // Select an option by visible text
	        dropdown.selectByVisibleText("Option 1");

	        // OR Select an option by index (index starts from 0)
	        // dropdown.selectByIndex(1);

	        // OR Select an option by value attribute
	        // dropdown.selectByValue("option_value");

	        // Get the selected option from the dropdown
	        WebElement selectedOption = dropdown.getFirstSelectedOption();
	        System.out.println("Selected option: " + selectedOption.getText());

	        // Close the WebDriver session
	        driver.quit();
	    }
	}

}
