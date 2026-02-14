Feature: As a customer I Should able login with wrong username and password and see the error message

  Scenario Outline: As customer i wont be able to login with worng username and passrod and see the error message
    Given I landed on the ecommerce webpage
    When I logged in to ecommerce website with <UserName> and <Password>
    Then I should see the Error message "Incorrect email or password."
    Examples:
      | UserName                  | Password  |
      | waisuddinkamall@gmail.com | Demo@1234 |
