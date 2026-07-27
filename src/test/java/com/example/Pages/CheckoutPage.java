package com.example.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
    WebDriver driver;

    By country = By.id("BillingNewAddress_CountryId");
    By city = By.id("BillingNewAddress_City");
    By first_address = By.id("BillingNewAddress_Address1");
    By second_address = By.id("BillingNewAddress_Address2");
    By zip_code = By.id("BillingNewAddress_ZipPostalCode");
    By phone_number = By.id("BillingNewAddress_PhoneNumber");
    By continue_btn = By.className("new-address-next-step-button");
    By payment_method = By.id("paymentmethod_2");
    By continue_payment_btn = By.className("payment-method-next-step-button");
    By card_name = By.id("CardholderName");
    By card_number = By.id("CardNumber");
    By card_code = By.id("CardCode");
    By continue_payment_info_btn = By.className("payment-info-next-step-button");
    By confirm_btn = By.cssSelector(".confirm-order-next-step-button");


    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void SelectCountry(Integer cont){
        Select select = new Select(driver.findElement(country));
        select.selectByIndex(cont);
    }

    public void setBillingAddress(String c, String adr1, String adr2, String code, String phone) {
        driver.findElement(city).sendKeys(c);
        driver.findElement(first_address).sendKeys(adr1);
        driver.findElement(second_address).sendKeys(adr2);
        driver.findElement(zip_code).sendKeys(code);
        driver.findElement(phone_number).sendKeys(phone);
        driver.findElement(continue_btn).click();
    }

    public void choosePaymentMethod() {
        driver.findElement(payment_method).click();
        driver.findElement(continue_payment_btn).click();
    }

    public void setPaymentInfos(String name, String number, String code) {
        driver.findElement(card_name).sendKeys(name);
        driver.findElement(card_number).sendKeys(number);
        driver.findElement(card_code).sendKeys(code);
        driver.findElement(continue_payment_info_btn).click();
    }

    public void clickConfirmBtn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirm_btn)).click();
    }
}
