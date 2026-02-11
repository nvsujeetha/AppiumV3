package testCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.ProductPage;
import utilities.RetryAnalyzer;
import testBase.BaseClass;

public class TC04_LetsShop extends BaseClass {

    private static final Logger log =
            LogManager.getLogger(TC04_LetsShop.class);

    @Test(
        groups = {"sanity", "regression"},
        retryAnalyzer = utilities.RetryAnalyzer.class
    )
    public void LetsShopTest() {

        log.info("===== Starting TC04_LetsShop =====");

        try {
            log.debug("Initializing HomePage");
            HomePage hp = new HomePage(getDriver());

            log.debug("Entering user name");
            hp.enterName("Suji");

            log.debug("Selecting gender: female");
            hp.selectGender("female");

            log.debug("Clicking on Let's Shop button");
            hp.letsShop();

            log.debug("Initializing ProductPage");
            ProductPage pp = new ProductPage(getDriver());

            log.debug("Fetching product page title");
            String title = pp.getproductPageTitle();
            log.info("Product page title displayed: {}", title);

            log.debug("Asserting product page title");
            Assert.assertEquals(
                    title,
                    "Products",
                    "Product page title validation failed"
            );

            log.info("✅ TC04_LetsShop PASSED");

        } catch (AssertionError ae) {
            log.error("❌ Assertion failed in TC04_LetsShop", ae);
            throw ae; // required for RetryAnalyzer

        } catch (Exception e) {
            log.error("❌ Unexpected exception in TC04_LetsShop", e);
            Assert.fail("Test failed due to unexpected exception: "
                    + e.getMessage());
        }
    }
}