package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseClass {

    // ================= LOGGER =================
    protected static final Logger log = LogManager.getLogger(BaseClass.class);

    // ================= THREADLOCAL DRIVER =================
    private static ThreadLocal<AndroidDriver> androidDriver = new ThreadLocal<>();

    public static AndroidDriver getDriver() {
        return androidDriver.get();
    }

    public Properties p;

    // ================= SETUP =================
    @BeforeClass(groups = {"sanity", "regression"})
    @Parameters({"deviceName", "systemPort"})
    public void configureAppium(
            @Optional("DefaultDevice") String deviceName,
            @Optional("8200") String systemPort)
            throws URISyntaxException, IOException {

        log.info("===== Starting Appium Configuration =====");
        log.debug("Device Name: {}", deviceName);
        log.debug("System Port: {}", systemPort);

        AndroidDriver localDriver = null;

        try {
        	FileReader file=new FileReader(".//src//test//resources//config.properties");
    		p = new Properties();
    		p.load(file);
            
            UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName(deviceName);
            // options.setSystemPort(Integer.parseInt(systemPort));

            options.setApp("F://AppiumV3//resources//General-Store.apk");
            options.setChromedriverExecutable(
                    System.getProperty("user.dir")
                            + "/src/test/resources/chromedriver.exe");

            log.debug("App Path: {}", options.getCapability("app"));
            log.debug("Chromedriver Path configured");

            log.info("Creating AndroidDriver session...");
            localDriver = new AndroidDriver(
                    new URI("http://127.0.0.1:4723").toURL(),
                    options
            );

            localDriver.manage()
                    .timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));

            androidDriver.set(localDriver);

            log.info("AndroidDriver session started successfully");

        } catch (Exception e) {
            log.error("❌ Failed to initialize Appium driver", e);
            throw e; // fail fast if driver setup fails
        }
    }

    // ================= TEARDOWN =================
    @AfterClass(groups = {"sanity", "regression"})
    public void tearDown() {

        log.info("===== Tearing down Appium session =====");

        try {
            if (getDriver() != null) {
                log.debug("Quitting AndroidDriver session");
                getDriver().quit();
                androidDriver.remove();
                log.info("AndroidDriver session quit successfully");
            } else {
                log.warn("Driver was null. Skipping quit operation.");
            }
        } catch (Exception e) {
            log.error("❌ Error occurred during driver teardown", e);
        }
    }

    // ================= SCREENSHOT =================
    public String captureScreen(String testName) {

        log.debug("Capturing screenshot for test: {}", testName);

        String timeStamp =
                new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

        try {
            File sourceFile =
                    ((TakesScreenshot) getDriver())
                            .getScreenshotAs(OutputType.FILE);

            String targetFilePath =
                    System.getProperty("user.dir")
                            + "\\screenshots\\"
                            + testName + "_" + timeStamp + ".png";

            File targetFile = new File(targetFilePath);
            sourceFile.renameTo(targetFile);

            log.info("Screenshot saved at: {}", targetFilePath);
            return targetFilePath;

        } catch (Exception e) {
            log.error("❌ Failed to capture screenshot for test: {}", testName, e);
            return null;
        }
    }
}