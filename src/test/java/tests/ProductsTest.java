package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {

    // Login and wait until Products page is loaded
    public void loginToApplication() {

        LoginPage loginPage = new LoginPage(page);

        // Login with valid credentials
        loginPage.login("standard_user", "secret_sauce");

        // Wait until inventory list is visible
        page.locator(".inventory_list").waitFor();
    }

    // Verify Products page title
    @Test
    public void verifyProductsPageTitle() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        Assert.assertEquals(productsPage.getPageTitle(), "Products");
    }

    // Verify total number of products
    @Test
    public void verifyProductCount() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        Assert.assertEquals(productsPage.getProductCount(), 6);
    }

    // Verify product names
    @Test
    public void verifyProductNames() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        Assert.assertEquals(
                productsPage.getFirstProductName(),
                "Sauce Labs Backpack"
        );

        productsPage.printAllProductNames();
    }

    // Verify first product price
    @Test
    public void verifyProductPrice() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        Assert.assertEquals(
                productsPage.getFirstProductPrice(),
                "$29.99"
        );
    }

    // Verify price Low to High sorting
    @Test
    public void verifyPriceLowToHighSorting() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        productsPage.sortByPriceLowToHigh();

        Assert.assertEquals(
                productsPage.getFirstProductName(),
                "Sauce Labs Onesie"
        );
    }

    // Verify price High to Low sorting
    @Test
    public void verifyPriceHighToLowSorting() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        productsPage.sortByPriceHighToLow();

        Assert.assertEquals(
                productsPage.getFirstProductName(),
                "Sauce Labs Fleece Jacket"
        );
    }

    // Verify name A to Z sorting
    @Test
    public void verifyNameAtoZSorting() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        productsPage.sortByNameAtoZ();

        Assert.assertEquals(
                productsPage.getFirstProductName(),
                "Sauce Labs Backpack"
        );
    }

    // Verify name Z to A sorting
    @Test
    public void verifyNameZtoASorting() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        productsPage.sortByNameZtoA();

        Assert.assertEquals(
                productsPage.getFirstProductName(),
                "Test.allTheThings() T-Shirt (Red)"
        );
    }
}