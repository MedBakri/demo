package com.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    By register_btn_nav = By.className("ico-register");
    By logout_btn_nav = By.className("ico-logout");
    By login_btn_nav = By.className("ico-login");
    By email_auth = By.id("Email");
    By password_auth = By.id("Password");
    By remember_me_auth = By.id("RememberMe");
    By login_btn_auth = By.className("login-button");
    By gift_card_btn = By.linkText("Gift Cards");
   // By gift_card_btn = By.cssSelector("a[href='/gift-cards']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickRegisterBtn() {
        driver.findElement(register_btn_nav).click();
    }

    public Boolean isLogOutBtnVisible() {
        return driver.findElement(logout_btn_nav).isDisplayed();
    }

    public void clickLogOutBtn() {
        driver.findElement(logout_btn_nav).click();
    }

    public void clickLoginBtn() {
        driver.findElement(login_btn_nav).click();
    }

    public void clickGiftCardBtn() {
        driver.findElement(gift_card_btn).click();
    }

    public void auth(String email, String password) {
        driver.findElement(email_auth).sendKeys(email);
        driver.findElement(password_auth).sendKeys(password);
        driver.findElement(remember_me_auth).click();
        driver.findElement(login_btn_auth).click();
    }
    
}
