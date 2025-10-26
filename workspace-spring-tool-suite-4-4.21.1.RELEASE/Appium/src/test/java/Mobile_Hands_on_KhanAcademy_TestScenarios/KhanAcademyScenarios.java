package Mobile_Hands_on_KhanAcademy_TestScenarios;

import java.net.MalformedURLException;
import java.util.concurrent.TimeUnit;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Mobile_Hannds_on_KhanAcademy_Capability.KhanAcademyCapabilites;
import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class KhanAcademyScenarios extends KhanAcademyCapabilites{
AndroidDriver<AndroidElement> driver;
	
	@BeforeTest
	public void bt() throws MalformedURLException {
		
	 driver = capabilties();
	 driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	 
	}
	@Test(enabled = false, priority = 0)
	public void test1() throws InterruptedException {
		System.out.println("KhanAcademy open");
		Thread.sleep(2000);
		
		driver.findElement(MobileBy.AccessibilityId("Search")).click();
		Thread.sleep(5000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Computing']")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Computer science theory']")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Cryptography']")).click();
		Thread.sleep(2000);
	}
	@Test(enabled = true, priority = 1)
	public void Tap_on_Bookmark_icon() throws InterruptedException {
		driver.findElement(MobileBy.AccessibilityId("Search")).click();
		Thread.sleep(5000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Computing']")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Computer science theory']")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Cryptography']")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("(//android.widget.Button[@content-desc=\"Add Bookmark\"])[1]/android.widget.ImageView")).click();
		Thread.sleep(2000);
		//driver.findElement(MobileBy.id("android:id/button2")).click();
		//Thread.sleep(5000);
		// AndroidElement element = driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Cryptography challenge 101\"))");
		// element.click();
		 AndroidElement element = driver.findElement(MobileBy.AndroidUIAutomator(
	                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
	                        "new UiSelector().text(\"Cryptography challenge 101\"))"));
		//Thread.sleep(10000);
		//driver.findElement(MobileBy.AndroidUIAutomator("UiSelector().text(\"Cryptography challenge 101\")")).click();
		//driver.findElement(MobileBy.xpath("//*[@text='Cryptography challenge 101']")).click();
		Thread.sleep(2000);
	    driver.findElement(MobileBy.xpath("(//android.widget.Button[@content-desc=\"Add Bookmark\"])[2]/android.widget.ImageView")).click();
	    Thread.sleep(3000);
	   // AndroidElement element1 = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector(new UiSelector().scrollable(true)).scrollIntoViiew(" + "new UiSelector().text(\"Modular arithmetic\"))"));
	    //Thread.sleep(2000);
	    AndroidElement element1 = driver.findElement(MobileBy.AndroidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                        "new UiSelector().text(\"Modular arithmetic\"))"));
	    Thread.sleep(2000);
	    driver.findElement(MobileBy.xpath("(//android.widget.Button[@content-desc=\"Add Bookmark\"])[1]/android.widget.ImageView")).click();
	    Thread.sleep(2000);
	    //3. Go back to Computer Science page > Tap on Information
	    //Theory > Scroll down and Bookmark “Modern Information Theory”
	    driver.pressKey(new KeyEvent(AndroidKey.BACK));
	    Thread.sleep(2000);

	}
	@Test(enabled = false, priority = 2)
	public void testCase3() throws InterruptedException {
		//3. Go back to Computer Science page > Tap on Information
		//Theory > Scroll down and Bookmark “Modern Information Theory”
		driver.findElement(MobileBy.AccessibilityId("Search")).click();
		Thread.sleep(5000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Computing']")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Computer science theory']")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Information theory']")).click();
		Thread.sleep(2000);
		//driver.findElement(MobileBy.xpath("//*[@text = 'Modern information theory']")).click();
		//Thread.sleep(2000);
		//driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Modern information theory\"))").click();
		
	}
	@Test(enabled = false, priority = 3)
	public void testCase4() throws InterruptedException {
		//4. Tap on “Bookmark” and verify all the bookmarks present in the page
		driver.findElement(MobileBy.xpath("//android.view.View[@content-desc=\"Bookmarks\"]/android.widget.ImageView")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Edit']")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("(//android.view.ViewGroup[@content-desc=\"Select bookmark\"])[1]/android.widget.ImageView")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Delete']")).click();
	}
	@Test(enabled = false, priority = 4)
	public void ChangeAppIcon() throws InterruptedException {
		driver.findElement(MobileBy.xpath("//android.widget.ImageView[@content-desc=\"Settings\"]")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'App icon']")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'Midnight']")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.xpath("//*[@text = 'CHANGE ICON']")).click();
		Thread.sleep(2000);
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		Thread.sleep(2000);
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		Thread.sleep(2000);
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		Thread.sleep(2000);
	}
}
