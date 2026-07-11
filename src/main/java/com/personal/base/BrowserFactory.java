package com.personal.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserFactory {

    private static WebDriver driver;

    public static WebDriver openBrowser(String url) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        return driver;




        
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static WebDriver closeBrowser() {
        driver.quit();
        return driver;
    }
}
