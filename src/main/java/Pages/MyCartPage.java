package Pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class MyCartPage {
    AndroidDriver driver;

    public MyCartPage(AndroidDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/productTV\" and @text=\"My Cart\"]")
    public WebElement myCartTitleText;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/plusIV")
    public WebElement plusButtonFirstProduct;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/minusIV")
    public WebElement minusButtonFirstProduct;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/removeBt")
    public WebElement removeItemButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    public WebElement proceedCheckOutButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noTV")
    public WebElement firstProductQuantity;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noItemTitleTV")
    public WebElement noItemsText;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/shoppingBt")
    public WebElement goShoppingButton;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc=\"Increase item quantity\"])[2]")
    public WebElement plusButtonSecondProduct;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc=\"Decrease item quantity\"])[2]")
    public WebElement minusButtonSecondProduct;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@content-desc=\"Removes product from cart\"])[2]")
    public WebElement removeSecondItemButton;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/noTV\"])[2]")
    public WebElement secondProductQuantity;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/itemsTV")
    public WebElement totalQuantityText;
}
