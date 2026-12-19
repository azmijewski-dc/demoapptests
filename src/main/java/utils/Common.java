package utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Collections;

public class Common extends AppiumTest {

    AndroidDriver driver;

    public Common(AndroidDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    public void assertElementDisplayed(WebElement locator) {
        try {
            Assert.assertTrue(locator.isDisplayed(), "Element with locator '" + locator + "' is not enabled.");
        } catch (Exception e) {
            Assert.fail("Element with locator '" + locator + "' is not enabled.");
        }
    }

    public void assertElementNotDisplayed(WebElement locator) {
        try {
            if (locator.isDisplayed()) {
                // Jeśli element jest widoczny, sprawdź, czy jest aktywny
                Assert.assertFalse(locator.isEnabled(), "Element with locator '" + locator + "' is enabled.");
            } else {
                // Jeśli element nie jest widoczny, nie zgłaszaj błędu testu
                System.out.println("Element with locator '" + locator + "' is not present or not displayed.");
            }
        } catch (NoSuchElementException e) {
            // Jeśli element nie istnieje, możesz to zarejestrować, ale nie zgłaszać błędu testu
            System.out.println("Element with locator '" + locator + "' is not present.");
        } catch (Exception e) {
            // Inne wyjątki
            Assert.fail("An unexpected error occurred while checking if the element is enabled: " + e.getMessage());
        }
    }

    public void swipeLeft(int startX, int startY, int endX, int endY) {
        swipe(startX, startY, endX, endY);
    }

    // Android back gesture: has to start at the very edge of the screen
    public void swipeBack() {
        int width = driver.manage().window().getSize().getWidth();
        int height = driver.manage().window().getSize().getHeight();
        swipe(1, height / 2, width / 2, height / 2);
    }

    private void swipe(int startX, int startY, int endX, int endY) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence sequence = new Sequence(finger, 0)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(sequence));
    }

    public long measureElementVisibilityTime(WebElement locator) {
        long startTime = System.currentTimeMillis();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.visibilityOfElementLocated((By) locator));
        } catch (Exception e) {
            System.err.println("Element not found or not visible within the timeout.");
            e.printStackTrace();
            return -1;
        }

        long endTime = System.currentTimeMillis();
        long visibilityTime = endTime - startTime;
        System.out.println("Time for element to be visible: " + visibilityTime + " ms");
        return visibilityTime;
    }

    public void swipeUp() {
        // Get the size of the screen
        int width = driver.manage().window().getSize().getWidth();
        int height = driver.manage().window().getSize().getHeight();

        // Calculate start and end points for the swipe action
        int startX = width / 2;
        int startY = (int) (height * 0.8);
        int endY = (int) (height * 0.2);

        // Perform swipe action
        swipe(startX, startY, startX, endY);
    }

    public boolean isElementVisible(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void swipeUpUntilVisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        while (!isElementVisible(element)) {
            swipeUp();
        }
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement findElementWithRetries(By locator, int retries, long delayInMillis) {
        WebElement element = null;
        for (int i = 0; i < retries; i++) {
            try {
                element = driver.findElement(locator);
                if (element.isDisplayed()) {
                    return element;  // Element found and displayed
                }
            } catch (NoSuchElementException e) {
                System.out.println("Element not found. Attempt " + (i + 1) + " of " + retries);
            }

            // Wait before retrying
            try {
                Thread.sleep(delayInMillis);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Element not found after " + retries + " attempts.");
        return null;  // Return null if element is not found after all retries
    }

    public void swipeUntilVisible(String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + text + "\"));"
        ));
    }

    public int getQuantityNo(WebElement element) {
        int quantity = Integer.parseInt(element.getText());
        return quantity;
    }
}
