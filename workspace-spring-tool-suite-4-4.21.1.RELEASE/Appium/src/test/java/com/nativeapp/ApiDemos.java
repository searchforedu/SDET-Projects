package com.nativeapp;

import java.net.MalformedURLException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.nativecapabalities.NativeCapabilities;

import io.appium.java_client.MobileBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.touch.LongPressOptions;
//static import for longpress
import static io.appium.java_client.touch.LongPressOptions.longPressOptions;
//static import of element
import static io.appium.java_client.touch.offset.ElementOption.element;
//static import of time
import static java.time.Duration.ofSeconds;

public class ApiDemos extends NativeCapabilities{

	AndroidDriver<AndroidElement> driver;
	
	@BeforeTest
	public void bt() throws MalformedURLException {
		
	 driver = capabilties();
	 driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	 
	  
	}
	
	@Test(enabled = false)
	public void test1() throws InterruptedException {
		System.out.println("ApiDemos open");
		//driver.findElement(MobileBy.AccessibilityId("Accessibility")).click();
		//Thread.sleep(2000);
		//driver.findElement(MobileBy.id("Accessibility Node Provide")).click();
		//driver.pressKey(new KeyEvent(AndroidKey.BACK));
		//Thread.sleep(2000);
		driver.findElement(MobileBy.AccessibilityId("Preference")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.AccessibilityId("3. Preference dependencies")).click();
		driver.findElement(MobileBy.id("android:id/checkbox")).click();
		//driver.findElement(MobileBy.xpath("//*[@text ='WiFi settings']")).click();
		//Second method is using text is androidUIAutomentor
		//We use AndroidUIAutometor to identify an element using an attribute
		//for using the attribute we have to use UISelector method
		driver.findElement(MobileBy.AndroidUIAutomator("UiSelector().text(\"WiFi settings\")")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.id("android:id/edit")).sendKeys("mahan");
		driver.findElement(MobileBy.id("android:id/button2")).click();
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		Thread.sleep(2000);
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		Thread.sleep(2000);
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		Thread.sleep(2000);
	}
	@Test (enabled = false)
	public void notification() {
		driver.openNotifications();
		driver.findElements(MobileBy.className("android.widget.ImageView")).get(4).click();
	}
	@Test(enabled = false)
	public void views() throws InterruptedException {
		
		// WebView
		//if you want to scroll you need 3 things
		//1. UiAutometor
		//2. UiScrollable
		//3. UiSelector
		//if you want to scroll to a particular element then we use scrollIntoView 
		
		//driver.findElement(MobileBy.AccessibilityId("Views")).click();
		//driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"))").click();
		driver.findElement(MobileBy.AccessibilityId("Views")).click();
		driver.findElement(MobileBy.AccessibilityId("Expandable Lists")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.AccessibilityId("1. Custom Adapter")).click();
		Thread.sleep(2000);
		
		AndroidElement longPressOnFishName = driver.findElement(MobileBy.AndroidUIAutomator("UiSelector().text(\"Fish Names\")"));
		TouchAction tA = new TouchAction(driver);
		tA.longPress(longPressOptions().withElement(element(longPressOnFishName)).withDuration(ofSeconds(2))).release().perform();
	}
	@Test(enabled = false)
	public void dragAndDrop() throws InterruptedException {
		//driver.findElement(MobileBy.AccessibilityId("Views")).click();
		//Thread.sleep(2000);
		/*
		driver.findElement(MobileBy.AccessibilityId("Date Widgets")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.AccessibilityId("2. Inline")).click();
		Thread.sleep(2000);
		
		TouchAction tA1 = new TouchAction(driver);
		AndroidElement hr = driver.findElement(MobileBy.AccessibilityId("12"));
		AndroidElement targethr1 = driver.findElement(MobileBy.AccessibilityId("3"));
		
		tA1.longPress(longPressOptions().withElement(element(hr)).withDuration(ofSeconds(3)))
		.moveTo(element(targethr1)).release().perform();
		
	
		Thread.sleep(2000);
		AndroidElement min = driver.findElement(MobileBy.AccessibilityId("15"));
		Thread.sleep(2000);
		AndroidElement targetMin = driver.findElement(MobileBy.AccessibilityId("30"));
		Thread.sleep(2000);
		tA1.longPress(longPressOptions().withElement(element(min)).withDuration(ofSeconds(3)))
		.moveTo(element(targetMin)).release().perform();
		*/
		//  Drag and Drop
		driver.findElement(MobileBy.AccessibilityId("Views")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.AccessibilityId("Drag and Drop")).click();
		TouchAction tA1 = new TouchAction(driver);
		AndroidElement target1 = driver.findElement(MobileBy.id("io.appium.android.apis:id/drag_dot_1"));
		AndroidElement target2 = driver.findElement(MobileBy.id("io.appium.android.apis:id/drag_dot_2"));
		
		tA1.longPress(longPressOptions().withElement(element(target1)).withDuration(ofSeconds(3)))
		.moveTo(element(target2)).release().perform();
		//driver.pressKey(new KeyEvent(AndroidKey..B))
	}
	@Test(enabled = true)
	public void sendSMS() throws InterruptedException {
		driver.findElement(MobileBy.AccessibilityId("OS")).click();
		//driver.pressKey(new KeyEvent(AndroidKey.BACK));
		Thread.sleep(2000);
		driver.findElement(MobileBy.AccessibilityId("SMS Messaging")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.AccessibilityId("Enable SMS broadcast receiver")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.id("io.appium.android.apis:id/sms_recipient")).sendKeys("(650) 555-1212");
		Thread.sleep(2000);
		driver.findElement(MobileBy.id("io.appium.android.apis:id/sms_content")).sendKeys("Hii Manoj");
		Thread.sleep(2000);
		driver.findElement(MobileBy.AccessibilityId("Send")).click();
		Thread.sleep(10000);
		driver.activateApp("com.google.android.apps.messaging");
		String text = driver.findElement(MobileBy.id("com.google.android.apps.messaging:id/conversation_snippet")).getText();
		System.out.println(text);
		Thread.sleep(2000);
		driver.activateApp("io.appium.android.apis");
		 
		
	}
	
}