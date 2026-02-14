Feature: As a customer I Should able add product to the card and checkout compelete the purches

  Background:
    Given I landed on the ecommerce webpage

  @Smoke
  Scenario Outline:
    Given I logged in to ecommerce website with <UserName> and <Password>
    When I add <productName> to the cart
    And I checkout <productName> and submit the order
    Then The "THANKYOU" message display on the confirmation page

    Examples:
      | UserName                 | Password | productName |
      | waisuddinkamal@gmail.com | Demo@123 | ZARA COAT 3 |
