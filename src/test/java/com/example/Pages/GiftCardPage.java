package com.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GiftCardPage {
    WebDriver driver;

    By add_to_cart_btn = By.className("product-box-add-to-cart-button");


    public GiftCardPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAddToCart() {
        driver.findElement(add_to_cart_btn).click();
    }
}
