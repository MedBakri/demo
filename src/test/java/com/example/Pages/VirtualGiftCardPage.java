package com.example.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class VirtualGiftCardPage {
    WebDriver driver;

    By recipient_name = By.id("giftcard_1_RecipientName");
    By recipient_email = By.id("giftcard_1_RecipientEmail");
    By add_to_cart_btn = By.id("add-to-cart-button-1");
    By msg_product_added = By.id("bar-notification");
    By shopping_cart_btn = By.linkText("shopping cart");

    public VirtualGiftCardPage(WebDriver driver){
        this.driver = driver;
    }

    public void setRecipientName(String name) {
        driver.findElement(recipient_name).sendKeys(name);
    }

    public void setRecipientEmail(String email) {
        driver.findElement(recipient_email).sendKeys(email);
    }

    public void clickAddToCart() {
        driver.findElement(add_to_cart_btn).click();
    }

    public void setInfosCard(String name, String email) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        setRecipientName(name);
        setRecipientEmail(email);
        clickAddToCart();
    }

    public String getMsgProduct() {
        return driver.findElement(msg_product_added).getText();
    }

    public void clickShoppingCart() {
        driver.findElement(shopping_cart_btn).click();
    }
}
