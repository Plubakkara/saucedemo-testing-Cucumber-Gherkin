Feature: Login

Scenario: Login successfully

    Given user is on the login page
    When user enters username "standard_user"
    And user enters password "secret_sauce"
    And user clicks the login
    Then product page should appear
    And the URL should contain "inventory.html"