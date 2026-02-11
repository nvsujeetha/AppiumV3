package pageObjects;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class WebView extends BasePage {
	
	//constructors
	AndroidDriver driver;
	public WebView(AndroidDriver driver)
	 {
			
			  super(driver);
	 }
	
	
	//locators
	
	@FindBy(name ="q")
	WebElement webViewSearch;
	
	//Action methods
	public void webViewSearchBox()
	{
		webViewSearch.sendKeys("CloudBerry QA Bootcamp");
		webViewSearch.sendKeys(Keys.ENTER);
		
	}

}
