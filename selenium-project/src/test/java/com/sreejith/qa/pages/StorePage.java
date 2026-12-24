package com.sreejith.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/** Page Object for the ShopKart catalogue, cart and checkout. */
public class StorePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = By.id("search-input");
    private final By searchButton = By.id("search-btn");
    private final By products = By.cssSelector("#product-list .product");
    private final By noResults = By.id("no-results");
    private final By cartCount = By.id("cart-count");
    private final By cartTotal = By.id("cart-total");
    private final By checkoutButton = By.id("checkout-btn");
    private final By checkoutName = By.id("checkout-name");
    private final By checkoutEmail = By.id("checkout-email");
    private final By checkoutAddress = By.id("checkout-address");
    private final By placeOrderButton = By.id("place-order-btn");
    private final By checkoutError = By.id("checkout-error");
    private final By orderSuccess = By.id("order-success");

    public StorePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int productCount() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("product-list")));
        return driver.findElements(products).size();
    }

    public List<String> productNames() {
        return driver.findElements(products).stream()
                .map(e -> e.getText().lines().findFirst().orElse(""))
                .toList();
    }

    /** Scrolls to centre first so the sticky site header never intercepts the click. */
    private void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center',behavior:'instant'})", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public void search(String query) {
        var input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(query);
        click(searchButton);
    }

    public boolean emptyStateVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(noResults)).isDisplayed();
    }

    public void addToCart(String productName) {
        By button = By.cssSelector("[data-product='" + productName + "']");
        click(button);
    }

    public String cartCount() {
        return driver.findElement(cartCount).getText().trim();
    }

    public String cartTotal() {
        return driver.findElement(cartTotal).getText().trim();
    }

    public void goToCheckout() {
        click(checkoutButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutName));
    }

    public void placeOrder() {
        click(placeOrderButton);
    }

    public void fillCheckout(String name, String email, String address) {
        type(checkoutName, name);
        type(checkoutEmail, email);
        type(checkoutAddress, address);
    }

    private void type(By locator, String text) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        field.clear();
        field.sendKeys(text);
    }

    public String checkoutError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutError)).getText();
    }

    public String orderSuccess() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccess)).getText();
    }
}
