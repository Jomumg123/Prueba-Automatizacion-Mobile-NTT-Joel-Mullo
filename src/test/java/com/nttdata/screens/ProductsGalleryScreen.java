package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsGalleryScreen extends PageObject {

    @AndroidFindBy(id ="com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement lbl_products_title;

    public boolean isGalleryLoaded() {
        waitForCondition().until(ExpectedConditions.visibilityOf(lbl_products_title));
        return lbl_products_title.isDisplayed();
    }

    public void clickProduct(String productName) {
        String expectedDesc = productName;
        // Si el feature dice "Sauce Labs Bolt - T-Shirt", el content-desc de la app no tiene guion.
        if (productName.equals("Sauce Labs Bolt - T-Shirt")) {
            expectedDesc = "Sauce Labs Bolt T-Shirt";
        } else if (productName.equals("Sauce Labs Bike Light")) {
            expectedDesc = "Sauce Labs Bike Light"; 
        }
        
        String xpath = String.format("//android.widget.ImageView[@content-desc=\"%s\"]", expectedDesc);
        WebElement product = getDriver().findElement(By.xpath(xpath));
        waitForCondition().until(ExpectedConditions.elementToBeClickable(product));
        product.click();
    }
}
