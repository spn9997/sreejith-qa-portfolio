Feature: ShopKart end-to-end shopping flow
  As a registered customer
  I want to log in, search products and place an order
  So that I can buy what I need

  Background:
    Given I open the ShopKart demo store

  Scenario: Invalid login shows an error
    When I log in with username "demo" and password "wrong"
    Then I should see the login error "Invalid username or password"
    And the store should stay hidden

  Scenario: Valid login opens the store
    When I log in with username "demo" and password "demo123"
    Then I should see the product catalogue with 6 products

  Scenario: Search filters the catalogue
    Given I am logged in as "demo"
    When I search for "headphones"
    Then only products matching "headphones" are shown

  Scenario: Search with no match shows empty state
    Given I am logged in as "demo"
    When I search for "television"
    Then no products are shown
    And the empty-state message is visible

  Scenario: Add to cart updates count and total
    Given I am logged in as "demo"
    When I add "Wireless Headphones" to the cart
    Then the cart count is 1
    And the cart total is "₹2,499"

  Scenario: Checkout validation and order placement
    Given I am logged in as "demo"
    And I add "Wireless Headphones" to the cart
    When I go to checkout and place the order with empty details
    Then I should see a checkout validation error
    When I check out with valid details
    Then my order is placed successfully
