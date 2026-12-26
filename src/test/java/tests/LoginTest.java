package tests;

import base.BaseTest;
import pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

@Epic("SauceDemo Automation")
@Feature("Login Functionality")
public class LoginTest extends BaseTest {

    @Test
    @Description("Verify login with valid username and password")
    @Severity(SeverityLevel.CRITICAL)
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(page.url().contains("inventory.html"));
    }

    @Test
    @Description("Verify login with invalid username and password")
    @Severity(SeverityLevel.NORMAL)
    public void invalidLoginTest() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.login("wrong_user", "wrong_password");

        String actualMessage = loginPage.getErrorMessage();

        Assert.assertTrue(
                actualMessage.contains("Username and password do not match")
        );
    }
}