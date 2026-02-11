package testCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.ProductPage;
import pageObjects.ViewCartPage;
import utilities.RetryAnalyzer;
import testBase.BaseClass;

public class TC06_TermsAndConditions extends BaseClass {

    private static final Logger log =
            LogManager.getLogger(TC06_TermsAndConditions.class);

    @Test(
        groups = {"regression"},
        retryAnalyzer = utilities.RetryAnalyzer.class
    )
    public void TermsAndConditionsTest() {

        log.info("===== Starting TC06_TermsAndConditions =====");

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

            log.debug("Scrolling to Terms and Conditions text");
            pp.scrollToText("Please read our terms of conditions");

            log.debug("Performing long press on Terms and Conditions");
            vp.longPressTerms(getDriver());

            log.debug("Closing Terms and Conditions dialog");
            vp.closeTerms();

            log.debug("Completing purchase");
            vp.completePurchaseButton();

            log.info("✅ TC06_TermsAndConditions PASSED");

        } catch (AssertionError ae) {
            log.error("❌ Assertion failed in TC06_TermsAndConditions", ae);
            throw ae; // required for RetryAnalyzer to trigger

        } catch (Exception e) {
            log.error("❌ Unexpected exception in TC06_TermsAndConditions", e);
            Assert.fail("Test failed due to unexpected exception: "
                    + e.getMessage());
        }
    }
}