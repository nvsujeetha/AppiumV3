package testCases;

import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import pageObjects.HomePage;
import pageObjects.ProductPage;
import pageObjects.ViewCartPage;
import pageObjects.WebView;
import utilities.RetryAnalyzer;
import testBase.BaseClass;

public class TC07_CompletePurchase extends BaseClass {

    private static final Logger log =
            LogManager.getLogger(TC07_CompletePurchase.class);

    @Test(
        groups = {"regression"},
        retryAnalyzer = utilities.RetryAnalyzer.class
    )
    public void CompletePurchaseTest() {

        log.info("===== Starting TC07_CompletePurchase =====");

        try {
            log.debug("Initializing HomePage");
            HomePage hp = new HomePage(getDriver());

            log.debug("Entering user name");
            hp.enterName("Suji");

            log.debug("Selecting gender: female");
            hp.selectGender("female");

            log.debug("Clicking on Let's Shop");
            hp.letsShop();

            log.debug("Initializing ProductPage");
            ProductPage pp = new ProductPage(getDriver());

            log.debug("Fetching product page title");
            String title = pp.getproductPageTitle();
            log.info("Product page title: {}", title);

            log.debug("Asserting product page title");
            Assert.assertEquals(
                    title,
                    "Products",
                    "Product page title validation failed"
            );

            log.debug("Scrolling to product: Jordan 6 Rings");
            hp.scrollToText("Jordan 6 Rings");

            log.debug("Adding product to cart");
            pp.addProduct();

            log.debug("Clicking cart button");
            pp.clickCartButton();

            log.debug("Initializing ViewCartPage");
            ViewCartPage vp = new ViewCartPage(getDriver());

            log.debug("Fetching cart page title");
            vp.getCartPageTitle();

            log.debug("Fetching product name from cart");
            String cartProductName = vp.getProductName();
            log.info("Product in cart: {}", cartProductName);

            log.debug("Asserting product name in cart");
            Assert.assertEquals(
                    cartProductName,
                    "Jordan 6 Rings",
                    "Incorrect product present in cart"
            );

            log.debug("Selecting email checkbox");
            vp.sendEmailCheckbox();

            log.debug("Completing purchase");
            vp.completePurchaseButton();

            log.debug("Fetching available contexts");
            Set<String> contexts = getDriver().getContextHandles();
            log.info("Available contexts: {}", contexts);

            log.debug("Switching to WebView context");
            getDriver().context("WEBVIEW_com.androidsample.generalstore");

            log.debug("Initializing WebView page");
            WebView wb = new WebView(getDriver());

            log.debug("Performing search in WebView");
            wb.webViewSearchBox();

            log.debug("Navigating back from WebView");
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));

            log.debug("Switching back to Native App context");
            getDriver().context("NATIVE_APP");

            log.debug("Verifying app launch page title");
            String launchText = hp.verifypageTitle();
            log.info("Launch page title after purchase: {}", launchText);

            log.debug("Asserting launch page title");
            Assert.assertEquals(
                    launchText,
                    "General Store",
                    "Failed to navigate back to home page"
            );

            log.info("✅ TC07_CompletePurchase PASSED");

        } catch (AssertionError ae) {
            log.error("❌ Assertion failed in TC07_CompletePurchase", ae);
            throw ae; // required for RetryAnalyzer to trigger

        } catch (Exception e) {
            log.error("❌ Unexpected exception in TC07_CompletePurchase", e);
            Assert.fail("Test failed due to unexpected exception: "
                    + e.getMessage());
        }
    }
}