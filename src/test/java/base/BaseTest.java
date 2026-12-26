package base;

import com.microsoft.playwright.Page;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected Page page;

    // Runs before every test method
    @BeforeMethod
    public void setUp() {

        DriverFactory.initBrowser();

        page = DriverFactory.getPage();

        page.navigate("https://www.saucedemo.com/");
    }

    // Runs after every test method
    @AfterMethod
    public void tearDown() {

        DriverFactory.closeBrowser();
    }
}
