package com.personal.pages;

import com.personal.base.BrowserFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasketPage {

    public static void addToCart() {

        BrowserFactory.getDriver()
                .findElement(By.id("a-autoid-1-announce"))
                .click();
    }

    public static void increaseQuantity(int quantity) {

        for (int i = 1; i < quantity; i++) {

            BrowserFactory.getDriver()
                    .findElement(By.cssSelector("span[data-a-selector='increment-icon']"))
                    .click();
        }
    }
}