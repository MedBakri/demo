package com.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;

    By check_agree = By.id("termsofservice");
    By checkout_btn = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void checkAgree() {
        driver.findElement(check_agree).click();
    }

    public void clickCheckoutBtn() {
        driver.findElement(checkout_btn).click();
    }
}
