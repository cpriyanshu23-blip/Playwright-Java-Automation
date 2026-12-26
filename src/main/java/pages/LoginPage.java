package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;

    // Constructor: receives page from BaseTest
    public LoginPage(Page page) {
        this.page = page;
    }

    // Locators
    private String username = "#user-name";
    private String password = "#password";
    private String loginButton = "#login-button";
    private String errorMessage = "[data-test='error']";

    // Enter username
    public void enterUsername(String user) {
        page.locator(username).fill(user);
    }

    // Enter password
    public void enterPassword(String pass) {
        page.locator(password).fill(pass);
    }

    // Click login
    public void clickLogin() {
        page.locator(loginButton).click();
    }

    // Complete login action
    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    // Get error message
    public String getErrorMessage() {
        return page.locator(errorMessage).innerText();
    }
}
