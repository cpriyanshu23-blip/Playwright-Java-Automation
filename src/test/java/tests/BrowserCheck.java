package tests;

import com.microsoft.playwright.*;

public class BrowserCheck {

    public static void main(String[] args) {

        // Playwright initialize
        Playwright playwright = Playwright.create();

        // Chromium browser launch
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        // New browser page create
        Page page = browser.newPage();

        // SauceDemo open
        page.navigate("https://www.saucedemo.com/");

        // Page title print
        System.out.println("Title: " + page.title());

        // Browser close
        browser.close();
        playwright.close();
    }
}