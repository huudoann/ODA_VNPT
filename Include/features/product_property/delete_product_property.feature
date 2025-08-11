@product
Feature: Product Property Management - Delete

  @Valid
  Scenario Outline: Delete existing product property successfully
    Given I login successful
    And I navigate to "Product Property" page
    When I click on the "Delete" icon of product property "<PropertyID>"
    And I confirm the delete action
    Then I should see "<SuccessMessage>"

    Examples:
      | PropertyID | SuccessMessage                       |
      | 10         | Delete product property successfully |
      | 11         | Delete product property successfully |

  @Invalid
  Scenario Outline: Try deleting product property with no selection
    Given I login successful
    And I navigate to "Product Property" page
    When I click on the "Delete" icon of product property "<PropertyID>"
    And I confirm the delete action
    Then I should see "<ErrorMessage>"

    Examples:
      | PropertyID | ErrorMessage|
      | 15         | No records selected yet.  |
