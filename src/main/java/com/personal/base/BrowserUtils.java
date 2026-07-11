package com.personal.base;
import org.openqa.selenium.WebDriver;


public class BrowserUtils {
    public static void openUrl(WebDriver driver, String url) {
        driver.get(url);
    }
}
