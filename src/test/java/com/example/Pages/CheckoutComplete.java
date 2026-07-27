package com.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutComplete {
    WebDriver driver;

    By continue_btn = By.className("order-completed-continue-button");

    public CheckoutComplete(WebDriver driver){
        this.driver = driver;
    }

    public void clickContinueBtn() {
        driver.findElement(continue_btn).click();
    }
}
