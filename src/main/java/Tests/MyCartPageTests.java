package Tests;

import Pages.CatalogPage;
import Pages.MyCartPage;
import Pages.ProductPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.AppiumTest;
import utils.Common;

import java.time.Duration;

public class MyCartPageTests extends AppiumTest {

    @Test
    public void shoppingCartGuiVerification() throws InterruptedException {
        CatalogPage catalog = new CatalogPage(driver);
        ProductPage products = new ProductPage(driver);
        MyCartPage myCart = new MyCartPage(driver);
        Common common = new Common(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        catalog.productFirst.click();
        wait.until(ExpectedConditions.visibilityOf(products.addToCartButton));
        products.addToCartButton.click();
        wait.until(ExpectedConditions.visibilityOf(products.cartIconNumber));
        Assert.assertEquals(common.getQuantityNo(products.cartIconNumber), 1);
        products.cartIcon.click();

        wait.until(ExpectedConditions.visibilityOf(myCart.myCartTitleText));
        Assert.assertEquals(common.getQuantityNo(myCart.firstProductQuantity), 1);
        myCart.plusButtonFirstProduct.click();
        Thread.sleep(1000);
        Assert.assertEquals(common.getQuantityNo(myCart.firstProductQuantity), 2);
        myCart.plusButtonFirstProduct.click();
        Thread.sleep(1000);
        Assert.assertEquals(common.getQuantityNo(myCart.firstProductQuantity), 3);
        myCart.minusButtonFirstProduct.click();
        Thread.sleep(1000);
        Assert.assertEquals(common.getQuantityNo(myCart.firstProductQuantity), 2);
        myCart.removeItemButton.click();
        wait.until(ExpectedConditions.visibilityOf(myCart.noItemsText));

        myCart.goShoppingButton.click();
        wait.until(ExpectedConditions.visibilityOf(catalog.productsTitleText));
        catalog.productFirst.click();
        wait.until(ExpectedConditions.visibilityOf(products.addToCartButton));
        products.addToCartButton.click();
        wait.until(ExpectedConditions.visibilityOf(products.cartIconNumber));
        common.swipeBack();
        wait.until(ExpectedConditions.visibilityOf(catalog.productsTitleText));

        catalog.productSecond.click();
        wait.until(ExpectedConditions.visibilityOf(products.addToCartButton));
        products.addToCartButton.click();
        wait.until(ExpectedConditions.visibilityOf(products.cartIconNumber));
        Assert.assertEquals(common.getQuantityNo(products.cartIconNumber), 2);
        products.cartIcon.click();
        wait.until(ExpectedConditions.visibilityOf(myCart.myCartTitleText));

        common.swipeUpUntilVisible(myCart.secondProductQuantity);
        myCart.plusButtonSecondProduct.click();
        Assert.assertEquals(common.getQuantityNo(myCart.secondProductQuantity), 2);
        Assert.assertEquals(common.getQuantityNo(products.cartIconNumber), 3);
        myCart.plusButtonFirstProduct.click();
        Assert.assertEquals(common.getQuantityNo(myCart.firstProductQuantity), 2);
        Assert.assertEquals(common.getQuantityNo(products.cartIconNumber), 4);
        myCart.removeSecondItemButton.click();
        Assert.assertEquals(common.getQuantityNo(products.cartIconNumber), 2);
    }
}
