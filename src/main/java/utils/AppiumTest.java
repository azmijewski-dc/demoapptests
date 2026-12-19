package utils;

import Pages.CatalogPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.net.URL;
import java.time.Duration;


public class AppiumTest {

    public AndroidDriver driver;

    public WebDriverWait wait;

    @BeforeTest(alwaysRun=true)
    public void setUp() throws Exception {
        UiAutomator2Options capabilities = new UiAutomator2Options()
                .setUdid("emulator-5554")
                .setAppPackage("com.saucelabs.mydemoapp.android")
                .setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity")
                .setAppWaitActivity("*");

        driver = new AndroidDriver(new URL("http://169.254.123.42:4723/"), capabilities);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        CatalogPage catalogPage = new CatalogPage(driver);
        wait.until(ExpectedConditions.visibilityOf(catalogPage.productsTitleText));
    }

    @AfterTest(alwaysRun=true)
    public void tearDown() {driver.quit();}
}