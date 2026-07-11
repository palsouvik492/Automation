package com.personal.tests;

import com.personal.base.BrowserFactory;
import com.personal.pages.BasketPage;
import com.personal.pages.SearchPage;
import org.openqa.selenium.WebDriver;

public class AmazonTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver =  BrowserFactory.openBrowser("https://www.amazon.in");
       Thread.sleep(5000);

///        LoginPage.login(driver, "abc@gmail.com", "password");

        SearchPage.searchProduct(driver, "lamp");

        BasketPage.addToCart();

        BasketPage.increaseQuantity(2);
        BrowserFactory.closeBrowser();
    }
}