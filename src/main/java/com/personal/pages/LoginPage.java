package com.personal.pages;

import com.personal.base.BrowserFactory;
import org.openqa.selenium.By;

public class LoginPage {

    public static void login(String email, String password) {

        BrowserFactory.getDriver().findElement(By.id("email")).sendKeys(email);
        BrowserFactory.getDriver().findElement(By.id("password")).sendKeys(password);
        BrowserFactory.getDriver().findElement(By.id("login")).click();
    }
}