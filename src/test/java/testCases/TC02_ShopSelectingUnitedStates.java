package testCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.BasePage;
import pageObjects.HomePage;
import utilities.RetryAnalyzer;
import testBase.BaseClass;

public class TC02_ShopSelectingUnitedStates extends BaseClass {

    private static final Logger log =
            LogManager.getLogger(TC02_ShopSelectingUnitedStates.class);

    @Test(
        groups = {"regression"},
        retryAnalyzer = utilities.RetryAnalyzer.class
    )
    public void ShopSelectingUnitedStatesTest() {

        log.info("===== Starting TC02_ShopSelectingUnitedStates =====");

        try {
            log.debug("Initializing BasePage");
            BasePage bp = new BasePage(getDriver());

            log.debug("Scrolling and selecting country: Egypt");
            bp.scrollToTextAndClick("Bahrain");

            log.debug("Initializing HomePage");
            HomePage hp = new HomePage(getDriver());

            log.debug("Entering user name");
            hp.enterName("Suji");

            log.debug("Selecting gender: female");
            hp.selectGender("female");

            log.debug("Clicking on Let's Shop button");
            hp.letsShop();

            log.info("✅ TC02_ShopSelectingUnitedStates PASSED");

        } catch (AssertionError ae) {
            log.error("❌ Assertion failed in TC02_ShopSelectingUnitedStates", ae);
            throw ae; // required for RetryAnalyzer

        } catch (Exception e) {
            log.error("❌ Unexpected exception in TC02_ShopSelectingUnitedStates", e);
            Assert.fail("Test failed due to unexpected exception: "
                    + e.getMessage());
        }
    }
}