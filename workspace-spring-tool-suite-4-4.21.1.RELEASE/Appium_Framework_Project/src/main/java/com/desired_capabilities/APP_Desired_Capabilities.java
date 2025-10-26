package com.desired_capabilities;

import java.io.FileReader;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.URL;
import java.util.Properties;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.remote.AndroidMobileCapabilityType;
import io.appium.java_client.remote.AutomationName;
import io.appium.java_client.remote.MobileCapabilityType;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class APP_Desired_Capabilities {
	
	public static String deviceName;
	public static String platformName;
	public static String appPackege;
	public static String appActivity;
	
	
	
	public AppiumDriverLocalService service;
	 //for starting the server
	 public AppiumDriverLocalService startServer()
	 {
	 boolean flag = checkifserverisRunning(4723);
	 if(!flag)
	 {
	 service = AppiumDriverLocalService.buildDefaultService();
	 service.start();
	 }
	 return service;
	 }
	 public static boolean checkifserverisRunning(int port)
	 {
	 boolean isServerRunning=false;
	 ServerSocket serversocket;
	 try{
	 serversocket = new ServerSocket(port);
	 serversocket.close();
	 }
	 catch(IOException e)
	 {
	 isServerRunning = true;
	 }
	 finally {
	 serversocket=null;
	 }
	 return isServerRunning;
	 }
	
	
	public static void startAmulator() throws IOException, InterruptedException {
		Runtime.getRuntime().exec(System.getProperty("user.dir")+ "\\src\\main\\resources\\extension.bat");
		Thread.sleep(5000);
	}
	
public static AndroidDriver<AndroidElement>capabilties(String deviceName, String platformName, String appPackege, String appActivity) throws IOException, InterruptedException {
	
	   FileReader fr = new FileReader(System.getProperty("user.dir")+ "\\src\\main\\java\\global.properties");
	   Properties properties = new Properties();
	   properties.load(fr);
	   
	   deviceName = properties.getProperty("deviceName");
	   platformName = properties.getProperty("platformName");
	   
	   appPackege = properties.getProperty("appPackege");
	   appActivity = properties.getProperty("appActivity");
	   
	   if(deviceName.equals("Hariom")) {
		   startAmulator();
		   Thread.sleep(5000);
	   }
		
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability(MobileCapabilityType.DEVICE_NAME, deviceName);
		dc.setCapability(MobileCapabilityType.PLATFORM_NAME, platformName);
		dc.setCapability(AndroidMobileCapabilityType.APP_PACKAGE, appPackege);
		dc.setCapability(AndroidMobileCapabilityType.APP_ACTIVITY, appActivity);
		dc.setCapability(MobileCapabilityType.NO_RESET, true);
		dc.setCapability(MobileCapabilityType.AUTOMATION_NAME, AutomationName.ANDROID_UIAUTOMATOR2);
		AndroidDriver<AndroidElement> driver = new AndroidDriver<AndroidElement>(new URL("http://0.0.0.0:4723/wd/hub"),dc);
		return driver;
	}
}
