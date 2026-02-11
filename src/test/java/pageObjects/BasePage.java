package pageObjects;

import java.time.Duration;

import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class BasePage {

	//constructor
			 AndroidDriver driver;
			 public BasePage(AndroidDriver driver)
			 {
					
					  this.driver =driver; 
					  //PageFactory.initElements(driver, this);
					 
				 PageFactory.initElements(
						    new AppiumFieldDecorator(driver, Duration.ofSeconds(10)),
						    this);
			 }
			 
			 public void scrollToText(String text) throws InterruptedException {
			 
			 driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(UiSelector().scrollable(true))"+
		    	    	".scrollTextIntoView(\""+text+"\")"));
			 }
			 public void scrollToTextAndClick(String text) {
				 driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(UiSelector().scrollable(true))"+
			    	    	".scrollTextIntoView(\""+text+"\")"));
		    	driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + text + "\")")).click();
			 }
			 
			 
			 
}
