package com.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    WebDriver driver;

    By gender_male = By.id("gender-male");
    By gender_female = By.id("gender-female");
    By firstName = By.id("FirstName");
    By lastName = By.id("LastName");
    By email = By.id("Email");
    By password = By.id("Password");
    By confirm_password = By.id("ConfirmPassword");
    By register_btn = By.id("register-button");
    By register_continue_btn = By.className("register-continue-button");
    
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void setGender(String gender) {
        if(gender == "M") {
            driver.findElement(gender_male).click();
        } else {
            driver.findElement(gender_female).click();
        }
    }

    public void setFirstName(String fn) {
        driver.findElement(firstName).sendKeys(fn);
    }

    public void setLastName(String ln) {
        driver.findElement(lastName).sendKeys(ln);
    }

    public void setEmail(String e) {
        driver.findElement(email).sendKeys(e);
    }

    public void setPassword(String p) {
        driver.findElement(password).sendKeys(p);
    }

    public void setConfirmPassword(String cp) {
        driver.findElement(confirm_password).sendKeys(cp);
    }

    public void clickRegisterBtn() {
        driver.findElement(register_btn).click();
    }

    public void clickContinueBtn() {
        driver.findElement(register_continue_btn).click();
    }

    public void register(String gender, String fn, String ln, String e, String p) {
        setGender(gender);
        setFirstName(fn);
        setLastName(ln);
        setEmail(e);
        setPassword(p);
        setConfirmPassword(p);
        clickRegisterBtn();
    }


}
