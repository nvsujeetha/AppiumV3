package testCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import utilities.RetryAnalyzer;
import testBase.BaseClass;

public class TC03_ValidateToastMessage extends BaseClass {

    private static final Logger log =
            LogManager.getLogger(TC03_ValidateToastMessage.class);

    @Test(
        groups = {"regression"},
        retryAnalyzer = utilities.RetryAnalyzer.class
    )
    public void ValidateToastMessageTest() {

        log.info("===== Starting TC03_ValidateToastMessage =====");

        try {
            log.debug("Initializing HomePage");
            HomePage hp = new HomePage(getDriver());

            log.debug("Selecting gender: female");
            hp.selectGender("female");

            log.debug("Clicking on Let's Shop without entering name");
            hp.letsShop();

            log.debug("Fetching toast message");
            String msg = hp.getToastMessage();
            log.info("Toast message displayed: {}", msg);

            log.debug("Asserting toast message");
            Assert.assertEquals(
                    msg,
                    "Please enter your name",
                    "Toast message validation failed"
            );

            log.info("✅ TC03_ValidateToastMessage PASSED");

        } catch (AssertionError ae) {
            log.error("❌ Assertion failed in TC03_ValidateToastMessage", ae);
            throw ae; // required for RetryAnalyzer to work

        } catch (Exception e) {
            log.error("❌ Unexpected exception in TC03_ValidateToastMessage", e);
            Assert.fail("Test failed due to unexpected exception: "
                    + e.getMessage());
        }
    }
}