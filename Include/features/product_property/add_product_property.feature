@product
Feature: Product Property Management - Add

  @Valid
  Scenario Outline: Add new product property successfully
    Given I login successful
    And I navigate to Product Property page
    When I click on the "Add" button
    And I input "<PropertyName>" into the "Product" field
    And I input "<ParentProperty>" into the "Parent Product" field
    And I select "<ProductGroup>" in the "Product Group" dropdown
    And I click on the "Save" button
    Then I should see "<SuccessMessage>"

    Examples:
      | PropertyName | ParentProperty | ProductGroup | SuccessMessage                       |
      | Color        | Parent Color   | VIPx99       | Create product property successfully |
      | Size         | Parent Size    | VIPx99       | Create product property successfully |
      | Material     | Parent Material| VIPx99       | Create product property successfully |

  @Invalid
  Scenario Outline: Validate required fields when adding
    Given I login successful
    And I navigate to Product Property page
    When I click on the "Add" button
    And I leave the "<FieldName>" field empty
    And I click on the "Save" button
    Then I should see "<ErrorMessage>"

    Examples:
      | FieldName       | ErrorMessage                  |
      | Property Name   | Property Name is required     |
      | Product Group   | Product Group is required     |