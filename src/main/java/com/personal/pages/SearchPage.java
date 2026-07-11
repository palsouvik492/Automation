package com.personal.pages;

import com.personal.base.BrowserFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage {

    public static void searchProduct(WebDriver driver, String product) {

        BrowserFactory.getDriver()
                .findElement(By.id("twotabsearchtextbox"))
                .sendKeys(product);

        BrowserFactory.getDriver()
                .findElement(By.id("nav-search-submit-button"))
                .click();

    }
}