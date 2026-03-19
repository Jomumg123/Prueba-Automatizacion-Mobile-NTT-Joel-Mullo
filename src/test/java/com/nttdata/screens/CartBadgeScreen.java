package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartBadgeScreen extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartTV")
    private WebElement cart_badge_number;

    public int getCartCount() {
        waitForCondition().until(ExpectedConditions.visibilityOf(cart_badge_number));
        String countText = cart_badge_number.getText();
        return Integer.parseInt(countText);
    }
}
