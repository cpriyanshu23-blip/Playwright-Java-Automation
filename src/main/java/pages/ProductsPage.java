
package pages;

import com.microsoft.playwright.Page;

public class ProductsPage {

    private Page page;

    // Constructor
    public ProductsPage(Page page) {
        this.page = page;
    }

    // Locators
    private String pageTitle = ".title";
    private String productNames = ".inventory_item_name";
    private String productPrices = ".inventory_item_price";
    private String sortDropdown = ".product_sort_container";
    private String cartIcon = ".shopping_cart_link";
    private String cartBadge = ".shopping_cart_badge";

    // Add to cart button
    private String backpackAddButton = "#add-to-cart-sauce-labs-backpack";
    private String backpackRemoveButton = "#remove-sauce-labs-backpack";

    // Get page title
    public String getPageTitle() {
        return page.locator(pageTitle).innerText();
    }

    // Get total product count
    public int getProductCount() {
        return page.locator(productNames).count();
    }

    // Get first product name
    public String getFirstProductName() {
        return page.locator(productNames).first().innerText();
    }

    // Get all product names
    public void printAllProductNames() {
        int count = getProductCount();

        for (int i = 0; i < count; i++) {
            System.out.println(
                    page.locator(productNames).nth(i).innerText()
            );
        }
    }

    // Get first product price
    public String getFirstProductPrice() {
        return page.locator(productPrices).first().innerText();
    }

    // Sort products by price: Low to High
    public void sortByPriceLowToHigh() {
        page.locator(sortDropdown).selectOption("lohi");
    }

    // Sort products by price: High to Low
    public void sortByPriceHighToLow() {
        page.locator(sortDropdown).selectOption("hilo");
    }

    // Sort products by name: A to Z
    public void sortByNameAtoZ() {
        page.locator(sortDropdown).selectOption("az");
    }

    // Sort products by name: Z to A
    public void sortByNameZtoA() {
        page.locator(sortDropdown).selectOption("za");
    }

    // Add backpack to cart
    public void addBackpackToCart() {
        page.locator(backpackAddButton).click();
    }

    // Remove backpack from products page
    public void removeBackpackFromProducts() {
        page.locator(backpackRemoveButton).click();
    }

    // Get cart badge count
    public String getCartCount() {
        return page.locator(cartBadge).innerText();
    }

    // Open cart
    public void openCart() {
        page.locator(cartIcon).click();
    }
}
