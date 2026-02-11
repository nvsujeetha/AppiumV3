📱 Mobile Automation Framework

A scalable Mobile Test Automation Framework built using Appium 2.x, Java, TestNG, and Page Object Model (POM) for automating Android and iOS mobile applications with clean architecture and configurable design.

✨ Framework Summary

This framework provides a robust foundation for mobile automation using Appium with:

Modular and reusable page objects

Config-driven execution

Support for emulators, simulators & real devices

Logging, reporting & parallel execution support

This makes it suitable for:

Real-world mobile automation

Portfolio or GitHub showcase

CI/CD integration (GitHub Actions, Jenkins, etc.)

📁 Project Structure
MobileAutomationFramework
├── src/main/java
│   ├── base            # Driver setup & common test base code
│   ├── pages           # Page Object classes
│   ├── utils           # Utilities (waits, gestures, config helpers, etc.)
│   └── constants       # Constants & enums
│
├── src/test/java
│   ├── tests           # Test classes
│   └── runners         # Optional TestNG runners
│
├── src/test/resources
│   ├── config.properties   # Environment & device configuration
│   ├── testdata           # Test data files
│   └── testng.xml         # TestNG suite
│
├── logs                # Automation logs
├── reports             # Test reports
├── screenshots         # Saved screenshots from test runs
├── pom.xml
└── README.md
🚀 Tech Stack
Area	Technology
Programming	Java
Automation	Appium 2.x
Test Framework	TestNG
Build Tool	Maven
Platforms	Android & iOS
Pattern	Page Object Model
⚙️ Prerequisites

To run the framework, ensure the following are installed:

✔ Java 11 or higher
✔ Maven
✔ Node.js
✔ Appium 2.x
✔ Android Studio (Android)
✔ Xcode (iOS – macOS only)

Install Appium and drivers:

npm install -g appium
appium driver install uiautomator2
appium driver install xcuitest

Verify Appium installation:

appium --version
🛠 Configuration

All execution and device settings are stored in:

src/test/resources/config.properties

Example Android config:

platformName=Android
deviceName=Pixel_Emulator
platformVersion=14
automationName=UiAutomator2
appPackage=com.example.app
appActivity=.MainActivity

Example iOS config:

platformName=iOS
deviceName=iPhone 15
platformVersion=17.2
automationName=XCUITest
bundleId=com.example.iosapp
▶️ How to Run Tests
🧪 Run All Tests
mvn test
📌 Run a Specific Test
mvn -Dtest=LoginTest test
📋 Run Using TestNG Suite
mvn -DsuiteXmlFile=testng.xml test
📌 Sample Test
@Test
public void verifyLogin() {
    loginPage.enterUsername("testuser");
    loginPage.enterPassword("password123");
    loginPage.tapLogin();
    Assert.assertTrue(homePage.isHomeDisplayed());
}
🔍 Features

✅ Page Object Model (POM) design pattern
✅ Config-driven execution
✅ Reusable gesture utilities (tap, long press, swipe, scroll)
✅ Support for Android & iOS
✅ TestNG default reporting
✅ Parallel execution support
✅ Extendable to Allure / Extent Reports

🧾 Reporting & Logs

After execution:

Reports are stored in the reports/ directory

Execution logs go to logs/

Screenshots are captured in screenshots/

📈 Best Practices

✔ Avoid hard-coded waits (Thread.sleep())
✔ Centralized driver and config management
✔ Separation between test logic and page logic
✔ Reusable utilities and gestures

🔄 Roadmap & Enhancements

🚀 CI/CD integration — GitHub Actions / Jenkins
🚀 Cloud test execution — BrowserStack / Sauce Labs
🚀 Dockerized execution setup
🚀 Retry mechanism & enhanced logging

👤 Author

Sujeetha Nallamilli

⭐ If you found this project useful, give it a ⭐ on GitHub!

If you want this converted into Markdown with badges (e.g., Maven build status, Appium version, Java version) or add CI/CD YAML examples—just tell me!
