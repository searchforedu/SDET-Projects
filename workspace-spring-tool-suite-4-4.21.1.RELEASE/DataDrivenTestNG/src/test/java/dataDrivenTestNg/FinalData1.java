package dataDrivenTestNg;


	import java.io.IOException;
	import org.apache.poi.EncryptedDocumentException;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;
	import io.github.bonigarcia.wdm.WebDriverManager;
	public class FinalData1 {
		WebDriver driver;
		@BeforeMethod (alwaysRun=true)
		public void setup() throws InterruptedException
		{
			WebDriverManager.chromedriver().setup();
			
			 driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://www.facebook.com/");
			
			Thread.sleep(4000);
		}
		
		@DataProvider(name="getdata") //(name="getdata") = (dataProvider="getdata") - we are basically mapping annotations here
		public Object[][] getdata () throws EncryptedDocumentException, IOException
		{
			//In this method, we have to call getdatafromExcelsheet() and we will store it in a variable
			//so lets create an object to access non static method
			
			DataFatch1 df= new DataFatch1();
			Object[][] data = df.getdatafromExcelsheet();
			
			return data;  //we are returning the data to a method with Test annotation(data contains rows & columns)
			//data will be passed onto (String uname, String pass)
			
		}
		
		@Test(dataProvider="getdata") //(name="getdata") = (dataProvider="getdata") - we are basically mapping annotations here
		public void login (String uname, String pass) throws InterruptedException
		{
			WebElement username = driver.findElement(By.id("email"));
			WebElement password = driver.findElement(By.id("pass"));
			
			username.sendKeys(uname);
			Thread.sleep(4000);
			password.sendKeys(pass);
			Thread.sleep(4000);
			
		}
		
		@AfterMethod(alwaysRun=true)
		public void teardown ()
		{
			driver.close();
		}
	
}
