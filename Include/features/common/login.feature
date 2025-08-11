Feature: Common Login

  Background:
    Given I open the browser and navigate to the login page
    When I input username "oda.superadmin@vnpt.vn" and password "ada@123"
    And I click the login button
    Then I should be redirected to the homepage
