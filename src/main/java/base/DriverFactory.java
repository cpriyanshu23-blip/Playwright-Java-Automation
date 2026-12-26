package base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.*;

public class DriverFactory {
    // Separate browser instances for parallel test execution
    private static ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    private static ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> context = new ThreadLocal<>();
    private static ThreadLocal<Page> page = new ThreadLocal<>();

    // Initialize browser
    public static void initBrowser() {

        playwright.set(Playwright.create());

        browser.set(playwright.get().chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(
                        Boolean.parseBoolean(System.getProperty("headless", "false"))
                )
        ));

        context.set(browser.get().newContext());

        page.set(context.get().newPage());
    }

    // Return current test's page
    public static Page getPage() {
        return page.get();
    }

    // Close browser and clean up
    public static void closeBrowser() {

        if (context.get() != null) context.get().close();
        if (browser.get() != null) browser.get().close();
        if (playwright.get() != null) playwright.get().close();

        page.remove();
        context.remove();
        browser.remove();
        playwright.remove();
    }
}
