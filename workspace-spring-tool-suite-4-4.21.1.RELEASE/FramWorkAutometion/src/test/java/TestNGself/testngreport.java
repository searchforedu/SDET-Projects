package TestNGself;
	import java.util.List;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;
    import org.testng.annotations.AfterClass;
    import org.testng.annotations.AfterMethod;
    import org.testng.annotations.BeforeClass;
    import org.testng.annotations.BeforeMethod;

	import org.testng.annotations.Test;
    import com.relevantcodes.extentreports.ExtentReports;
    import com.relevantcodes.extentreports.ExtentTest;
    import com.relevantcodes.extentreports.LogStatus;

    import io.github.bonigarcia.wdm.WebDriverManager;

	public class testngreport {
		WebDriver driver;
		ExtentReports er;
		ExtentTest test;
		
		@BeforeClass
		public void reportgenerate() {
			 er = new ExtentReports(System.getProperty("user.dir")+"/TestNGReport.html");
		     test = er.startTest("Rhulshetty Test");
		}
		@BeforeMethod
		public void setup() throws InterruptedException
		{
			WebDriverManager.chromedriver().setup();
			
			 driver = new ChromeDriver();
				test.log(LogStatus.PASS, "URL is opened");
				
				driver.manage().window().maximize();
				
				driver.get("https://rahulshettyacademy.com/AutomationPractice/");
				Thread.sleep(4000);
		}
		@Test (priority =0)
		public void checkbox() throws InterruptedException
		{
	     WebElement checkbox1 = driver.findElement(By.id("checkBoxOption1"));
	     checkbox1.click();	 
	      Thread.sleep(4000);
		  test.log(LogStatus.PASS, "Check box is selectected");
		  
		  if(checkbox1.isSelected()) {
			  test.log(LogStatus.FAIL, "Check box is not selectected");
		  }
		}
		@Test (priority =1)
		public void multiplecheckbox () throws InterruptedException
		{
			List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
			
				for (WebElement check: checkboxes)
				{
					check.click();
				}
				Thread.sleep(4000);
				test.log(LogStatus.PASS, " Multipale Check box is selectected");		
		}
		@Test(priority =2)
			public void radiobutton() throws InterruptedException
		{
			driver.findElement(By.xpath("//input[@value='radio1']")).click();
		      Thread.sleep(4000);
				test.log(LogStatus.PASS, " Radio button is selectected");
		}
		@Test(priority =3)
			public void multipleradiobutton() throws InterruptedException
			{
	        List<WebElement> radios = driver.findElements(By.name("radioButton"));
			
			for (WebElement check: radios)
			{
				check.click();
			}
		      Thread.sleep(4000);
				test.log(LogStatus.PASS, " Multiple Radio button is selectected");

			}
		@Test (priority =4)
			public void textbox() throws InterruptedException
			{
				driver.findElement(By.id("autocomplete")).sendKeys("India");
			      Thread.sleep(4000);
					test.log(LogStatus.PASS, " Select  is selectected");

			}
		@Test (priority =5)
			public void dropdown() throws InterruptedException
			{
		   WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
			Select s = new Select(dropdown);
			s.selectByVisibleText("Option2");
		      Thread.sleep(4000);
				test.log(LogStatus.PASS, " DropDown is selectected");
			}
		@AfterMethod
			public void teardown ()
			{
				driver.close();
			}
		@AfterClass
		public void reportflush() {
			er.endTest(test);
			er.flush();
		}

}
