package testCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import utilities.RetryAnalyzer;
import testBase.BaseClass;

public class TC01_LaunchApp extends BaseClass {

    private static final Logger log =
            LogManager.getLogger(TC01_LaunchApp.class);

    @Test(
        groups = {"sanity", "regression"},
        retryAnalyzer = utilities.RetryAnalyzer.class
    )
    public void LaunchAppTest() {

        log.info("===== Starting TC01_LaunchApp =====");

        try {
            log.debug("Initializing HomePage object");
            HomePage hp = new HomePage(getDriver());

            log.debug("Fetching launch page title");
            String launchText = hp.verifypageTitle();
            log.info("Launch page title displayed: {}", launchText);

            log.debug("Asserting launch page title");
            Assert.assertEquals(
                    launchText,
                    "General Store",
                    "Launch page title does not match"
            );

            log.info("✅ LaunchAppTest PASSED");

        } catch (AssertionError ae) {
            log.error("❌ Assertion failed in LaunchAppTest", ae);
            throw ae; // required for RetryAnalyzer to trigger

        } catch (Exception e) {
            log.error("❌ Unexpected exception in LaunchAppTest", e);
            Assert.fail("Test failed due to unexpected exception: "
                    + e.getMessage());
        }
    }
}