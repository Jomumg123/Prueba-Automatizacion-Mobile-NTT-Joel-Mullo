package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductDetailsScreen extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/plusIV")
    private WebElement btn_plus;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement btn_add_to_cart;

    public void setQuantity(int units) {
        if (units > 1) {
            waitForCondition().until(ExpectedConditions.elementToBeClickable(btn_plus));
            for (int i = 1; i < units; i++) {
                btn_plus.click();
            }
        }
    }

    public void addToCart() {
        waitForCondition().until(ExpectedConditions.elementToBeClickable(btn_add_to_cart));
        btn_add_to_cart.click();
    }
}
