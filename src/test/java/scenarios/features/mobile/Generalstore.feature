Feature: General Store Application – End to End Validation

  Background:
    Given  General Store application is launched
    When  user completes the initial form

  @smoke @e2e @test
  Scenario: Validate end to end purchase flow
    When  user adds multiple products to the cart
    And  user opens the cart screen
    Then  cart total should match the calculated product total


  @regression @Fbcartcount @test
  Scenario: Validate app state after background and foreground
    When  user adds a product to the cart
    And  User sent app to background
    And  User brought back app to foreground
    Then User should retain previously added products in cart
#
  @regression @noReset @test
  Scenario: Validate app relaunch without reinstall
    When  user adds a single product to the cart
    And   user terminates the app
    And   user relaunches the app
    Then  cart data should be retained

  @completePurchase @test
  Scenario: Validate End to End purchase product
    When User added four products into cart
    And  user opens the cart screen
    Then validate the added product total price
    And User click proceed to checkout button
    Then User switch to Webview
    And User verifies the title of the page
    Then User Return to native app

