package tests;

import base.BaseTest;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // Valid login test
    @Test
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.login("standard_user", "secret_sauce");

        // Verify successful login by checking page URL
        Assert.assertTrue(page.url().contains("inventory.html"));
    }

    // Invalid login test
    @Test
    public void invalidLoginTest() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.login("wrong_user", "wrong_password");

        // Verify error message
        String actualMessage = loginPage.getErrorMessage();

        Assert.assertTrue(actualMessage.contains("Username and password do not match"));
    }
}
