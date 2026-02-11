package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductPage extends BasePage {
	//constructor
	AndroidDriver driver;
	 public ProductPage(AndroidDriver driver)
	 {
		super(driver);
	 }
	 
	//locators
	/*
	 * @FindBy(xpath =
	 * "//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/toolbar_title\"]")
	 * WebElement productPageTitle;
	 */
	 
	 @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.androidsample.generalstore:id/toolbar_title\")")
		WebElement productPageTitle;
	 @FindBy(id="com.androidsample.generalstore:id/productName")
	 List<WebElement> products;
	 @AndroidFindBy(id="com.androidsample.generalstore:id/productAddCart")
	 List<WebElement> addToCart;
	 @AndroidFindBy(uiAutomator = "new UiSelector().text(\"ADDED TO CART\")")
	 WebElement getText;
	 @AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
     WebElement cartButton;
	
	 
	 //Action Methods
	 
	 public String getproductPageTitle()
	 {
		 return productPageTitle.getText();
	 }
	 
	 public void addProduct() throws InterruptedException
	 {
		 //driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" + ".scrollTextIntoView(\"Jordan 6 Rings\")"));
		 Thread.sleep(5000);
		 for (int i = 0; i < products.size(); i++) {
				String productName = products.get(i).getText();
				if (productName.equalsIgnoreCase("Jordan 6 Rings")) {
					addToCart.get(i).click();
					break; // stop after clicking once
				}
			}
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	 }
	 public String getAddToCarttext()
	 {
		 return getText.getText();
	 }
	 public void clickCartButton()
	 {
		 cartButton.click();
	 }
	
}
