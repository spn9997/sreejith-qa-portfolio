package com.sreejith.qa.steps;

import com.sreejith.qa.pages.LoginPage;
import com.sreejith.qa.pages.StorePage;
import com.sreejith.qa.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

/** Step definitions binding the Gherkin scenarios to the Page Objects. */
public class ShopKartSteps {

    private LoginPage loginPage() {
        return new LoginPage(DriverFactory.getDriver());
    }

    private StorePage storePage() {
        return new StorePage(DriverFactory.getDriver());
    }

    @Given("I open the ShopKart demo store")
    public void openStore() {
        loginPage().open(System.getProperty("base.url"));
    }

    @Given("I am logged in as {string}")
    public void loggedInAs(String username) {
        loginPage().login(username, "demo123");
        Assert.assertTrue(loginPage().storeVisible(), "Store should open after login");
    }

    @When("I log in with username {string} and password {string}")
    public void login(String username, String password) {
        loginPage().login(username, password);
    }

    @Then("I should see the login error {string}")
    public void loginError(String expected) {
        Assert.assertTrue(loginPage().errorMessage().contains(expected),
                "Login error should contain '" + expected + "', got: " + loginPage().errorMessage());
    }

    @And("the store should stay hidden")
    public void storeHidden() {
        Assert.assertFalse(loginPage().storeVisible(), "Store must stay hidden on failed login");
    }

    @Then("I should see the product catalogue with {int} products")
    public void catalogueWithProducts(int expected) {
        Assert.assertTrue(loginPage().storeVisible(), "Catalogue should be visible");
        Assert.assertEquals(storePage().productCount(), expected);
    }

    @When("I search for {string}")
    public void search(String query) {
        storePage().search(query);
    }

    @Then("only products matching {string} are shown")
    public void onlyMatchingShown(String query) {
        List<String> names = storePage().productNames();
        Assert.assertFalse(names.isEmpty(), "Search should return matches");
        Assert.assertTrue(names.stream().allMatch(n -> n.toLowerCase().contains(query.toLowerCase())),
                "Every result should match '" + query + "': " + names);
    }

    @Then("no products are shown")
    public void noProducts() {
        Assert.assertEquals(storePage().productCount(), 0);
    }

    @And("the empty-state message is visible")
    public void emptyState() {
        Assert.assertTrue(storePage().emptyStateVisible());
    }

    @When("I add {string} to the cart")
    public void addToCart(String product) {
        storePage().addToCart(product);
    }

    @Then("the cart count is {int}")
    public void cartCount(int expected) {
        Assert.assertEquals(storePage().cartCount(), String.valueOf(expected));
    }

    @And("the cart total is {string}")
    public void cartTotal(String expected) {
        Assert.assertEquals(storePage().cartTotal(), expected);
    }

    @When("I go to checkout and place the order with empty details")
    public void checkoutEmpty() {
        storePage().goToCheckout();
        storePage().placeOrder();
    }

    @Then("I should see a checkout validation error")
    public void checkoutError() {
        Assert.assertTrue(storePage().checkoutError().contains("Please provide"),
                "Validation error expected, got: " + storePage().checkoutError());
    }

    @When("I check out with valid details")
    public void checkoutValid() {
        storePage().fillCheckout("Sreejith P N", "sreejith@example.com", "Thodupuzha, Kerala");
        storePage().placeOrder();
    }

    @Then("my order is placed successfully")
    public void orderPlaced() {
        Assert.assertTrue(storePage().orderSuccess().contains("Order placed successfully"),
                "Order confirmation expected, got: " + storePage().orderSuccess());
    }
}
