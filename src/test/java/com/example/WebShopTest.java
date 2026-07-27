package com.example;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.example.Pages.CartPage;
import com.example.Pages.CheckoutComplete;
import com.example.Pages.CheckoutPage;
import com.example.Pages.GiftCardPage;
import com.example.Pages.HomePage;
import com.example.Pages.RegisterPage;
import com.example.Pages.VirtualGiftCardPage;

/**
 * Unit test for simple App.
 */
public class WebShopTest 
{
    WebDriver driver;
    HomePage homePage;
    RegisterPage registerPage;
    GiftCardPage giftCardPage;
    VirtualGiftCardPage virtualGiftCardPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;
    CheckoutComplete checkoutComplete;
    String password = "KqAZBs@$#Gf$p8";
    String email = "test12Ba"+ Math.floor(Math.random()*1000) +"#rt@gmail.com";

    @BeforeEach
    public void setUp(){
        driver = new FirefoxDriver();
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        giftCardPage = new GiftCardPage(driver);
        virtualGiftCardPage = new VirtualGiftCardPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        checkoutComplete = new CheckoutComplete(driver);

        driver.get("https://demowebshop.tricentis.com/");
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void parcoursWebShop(){
        homePage.clickRegisterBtn();
        assertEquals("https://demowebshop.tricentis.com/register", driver.getCurrentUrl());

        registerPage.register("M", "Med", "Bakri", this.email, this.password);

        assertEquals("https://demowebshop.tricentis.com/registerresult/1", driver.getCurrentUrl());

        registerPage.clickContinueBtn();

        assertTrue(homePage.isLogOutBtnVisible());

        homePage.clickLogOutBtn();

        homePage.clickLoginBtn();

        homePage.auth(this.email, this.password);

        homePage.clickGiftCardBtn();

        assertEquals("https://demowebshop.tricentis.com/gift-cards", driver.getCurrentUrl());
        
        giftCardPage.clickAddToCart();


        // assertEquals("https://demowebshop.tricentis.com/5-virtual-gift-card", driver.getCurrentUrl());

        virtualGiftCardPage.setInfosCard("Med Bakri", this.email);

        // assertEquals("The product has been added to your shopping cart", virtualGiftCardPage.getMsgProduct());

        virtualGiftCardPage.clickShoppingCart();

        assertEquals("https://demowebshop.tricentis.com/cart", driver.getCurrentUrl());

        cartPage.checkAgree();

        cartPage.clickCheckoutBtn();

        assertEquals("https://demowebshop.tricentis.com/onepagecheckout", driver.getCurrentUrl());

        checkoutPage.SelectCountry(1);
        checkoutPage.setBillingAddress("Paris", "Adresse 1", "Adresse 2", "54000", "099999990");

        checkoutPage.choosePaymentMethod();

        checkoutPage.setPaymentInfos("Med Bakri", "4192 5661 7207 0120", "434");

        checkoutPage.clickConfirmBtn();

        // assertEquals("https://demowebshop.tricentis.com/checkout/completed/", driver.getCurrentUrl());

        checkoutComplete.clickContinueBtn();

        // checkoutPage.clickConfirmBtn();

       // driver.close();
    }
}
