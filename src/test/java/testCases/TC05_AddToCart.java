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

public class TC05_AddToCart extends BaseClass {

    private static final Logger log =
            LogManager.getLogger(TC05_AddToCart.class);

    @Test(
        groups = {"regression"},
        retryAnalyzer = utilities.RetryAnalyzer.class
    )
    public void AddToCartTest() {

        log.info("===== Starting TC05_AddToCart =====");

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

            log.debug("Fetching product name from cart");
            String cartProductName = vp.getProductName();
            log.info("Product name in cart: {}", cartProductName);

            log.debug("Asserting cart product name");
            Assert.assertEquals(
                    cartProductName,
                    "Jordan 6 Rings",
                    "Incorrect product added to cart"
            );

            log.info("✅ TC05_AddToCart PASSED");

        } catch (AssertionError ae) {
            log.error("❌ Assertion failed in TC05_AddToCart", ae);
            throw ae; // required for RetryAnalyzer to trigger

        } catch (Exception e) {
            log.error("❌ Unexpected exception in TC05_AddToCart", e);
            Assert.fail("Test failed due to unexpected exception: "
                    + e.getMessage());
        }
    }
}