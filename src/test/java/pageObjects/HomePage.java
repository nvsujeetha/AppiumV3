package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class HomePage extends BasePage {
	
	//constructor
	AndroidDriver driver;
	 public HomePage(AndroidDriver driver)
	 {
			
			super(driver);
	 }
	
	//locators
	@AndroidFindBy(id="com.androidsample.generalstore:id/toolbar_title")
	 WebElement pageTitle;
	 @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Your Name\"]")
	WebElement yourName;
	 @FindBy(id = "com.androidsample.generalstore:id/spinnerCountry")
	 WebElement countryDropDown;
	 @AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	 WebElement nameField;
	 @AndroidFindBy(id="com.androidsample.generalstore:id/radioMale")
	 WebElement maleRadioButton;
	 @AndroidFindBy(id="com.androidsample.generalstore:id/radioFemale")
	 WebElement femaleRadioButton;
	 @AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	 WebElement letsShopButton;
	 @AndroidFindBy(xpath="//android.widget.Toast[1]")
	 WebElement toastMessage;
	
	//Action Methods
	 
    public String verifypageTitle()
    {
    	return pageTitle.getText();
    }
    public String verifyYourName()
    {
    	return yourName.getText();
    }
    public void enterName(String name)
    {
    	nameField.sendKeys(name);
    }
    public void selectCountry(String text) throws InterruptedException
    {
    	countryDropDown.click();
    	
    	    	
    }
     public void selectGender(String gender)
     {
    	switch(gender.toLowerCase())
    	{
    	case "male":
    		maleRadioButton.click();
    		break;
    	case "female":
    		femaleRadioButton.click();
    		break;
    	default:
    		
    		throw new IllegalArgumentException("Unexpected gender value encountered: " + gender + ". There is no corresponding radio button.");
    		}
     }
     
     public void letsShop()
     {
    	 letsShopButton.click();
     }
     public String getToastMessage()
     {
    	 return toastMessage.getText();
     }
}
