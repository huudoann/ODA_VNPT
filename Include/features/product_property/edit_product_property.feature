@product
Feature: Product Property Management - Edit

  @Valid
  Scenario Outline: Edit existing product property successfully
    Given I login successful
    And I navigate to "Product Property" page
    And I click on the "Edit" icon of product property "<PropertyID>"
    When I input "<NewParentProduct>" into the "Parent Product" field
    And I navigate to "Specification" tab
    And I click on the "Save" button
    Then I should see "<SuccessMessage>"

    Examples:
      | PropertyID | NewParentProduct                        | SuccessMessage                          |
      | 1          | Updated Parent Product for automation   | Update product property successfully    |
      | 2          | Updated Parent for testing              | Update product property successfully    |
      | 3          | Parent Product Changed by automation    | Update product property successfully    |

  @Invalid
  Scenario Outline: Edit existing product property with invalid data
    Given I login successful
    And I navigate to "Product Property" page
    And I click on the "Edit" icon of product property "<PropertyID>"
    When I input "<NewParentProduct>" into the "Parent Product" field
    And I navigate to "Specification" tab
    And I click on the "Save" button
    Then I should see "<ErrorMessage>"

    Examples:
      | PropertyID | NewParentProduct | ErrorMessage                   |
      | 4          |                  | Parent Product is required     |