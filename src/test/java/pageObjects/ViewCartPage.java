package pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.PageFactory;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;


public class ViewCartPage extends BasePage {
		//constructor
			AndroidDriver driver;
			Actions actions;
			 public ViewCartPage(AndroidDriver driver)
			 {
					
				 super(driver);
			 }
		 
	//locators
		 @AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/toolbar_title\"]")
		 WebElement cartPageTitle;
		 @AndroidFindBy(id="com.androidsample.generalstore:id/productName")
		 WebElement productNameInCart;
		 @AndroidFindBy(className = "android.widget.CheckBox")
		 WebElement sendEmails;
		 @AndroidFindBy(id="com.androidsample.generalstore:id/btnProceed")
		 WebElement completePurchase;
		 @AndroidFindBy(id="com.androidsample.generalstore:id/termsButton")
		 WebElement termsButton;
		 @AndroidFindBy(id="com.androidsample.generalstore:id/alertTitle")
		 WebElement termsAlert;
		 @AndroidFindBy(className = "android.widget.Button")
		 WebElement closeButton;
		 
	//Action Methods
		 
		 public String getCartPageTitle()
		 {
			 return cartPageTitle.getText();
		 }
		 public String getProductName()
		 {
			 return productNameInCart.getText();
		 }
         public void sendEmailCheckbox()
         {
        	sendEmails.click();
         }
         public void completePurchaseButton() throws InterruptedException
         {
        	 completePurchase.click();
        	 Thread.sleep(3000);
         }
         public void longPressTerms(WebDriver driver) throws InterruptedException
         {
        	 System.out.println(termsButton.isDisplayed());
             System.out.println(termsButton.isEnabled());
				
        	 ((JavascriptExecutor) driver).executeScript(
        			    "mobile: longClickGesture",
        			    ImmutableMap.of(
        			        "elementId", ((RemoteWebElement) termsButton).getId(),
        			        "duration", 2000  )); // 👈 REQUIRED (milliseconds)
        			    
        	
				             
     		}
     		public void closeTerms()
     		{
        	 closeButton.click();
         }
         public String termsAlertMessage()
         {
        	 return termsAlert.getText();
         }
			/*
			 * public void clickClose() { closeButton.click(); }
			 */
         
}
