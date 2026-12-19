package Pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CatalogPage {
    AndroidDriver driver;

    public CatalogPage(AndroidDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"title\"]")
    public WebElement productsTitleText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Product Title\" and @text=\"Sauce Labs Backpack\"]/preceding-sibling::*[@content-desc=\"Product Image\"]")
    public WebElement productFirst;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Product Title\" and @text=\"Sauce Labs Backpack (orange)\"]/preceding-sibling::*[@content-desc=\"Product Image\"]")
    public WebElement productSecond;
}

