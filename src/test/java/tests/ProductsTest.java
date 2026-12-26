
package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {

    // Common login method
    public void loginToApplication() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("standard_user", "secret_sauce");
    }

    // Verify products page title
    @Test
    public void verifyProductsPageTitle() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products"
        );
    }

    // Verify total products count
    @Test
    public void verifyProductCount() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        Assert.assertEquals(
                productsPage.getProductCount(),
                6
        );
    }

    // Verify product names
    @Test
    public void verifyProductNames() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(page);

        productsPage.printAllProductNames();

        Assert.assertEquals(
                productsPage.getFirstProductName(),
                "Sauce Labs Backpack"
        );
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

    // Verify sorting by price: Low to High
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

    // Verify sorting by price: High to Low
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

    // Verify sorting by name: A to Z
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

    // Verify sorting by name: Z to A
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
