# The '@warehouse' tag can be used to run only tests related to warehouse management.
@warehouse
Feature: Warehouse Management
  As a warehouse manager,
  I want to manage warehouse data through an API,
  So that I can create, update, and delete warehouses and ensure data integrity.

  # The 'Background' section defines steps that run before each scenario in the feature file.
  # This is useful for setting up a consistent state for every test.
  Background:
    Given the service is running
    # This step might be implemented to clear any existing test data or
    # configure the REST client (e.g., RestAssured).

  # === Scenario: Create a new warehouse successfully ===
  # This scenario tests the happy path for the POST /warehouse endpoint.
  @create
  Scenario: Create a new warehouse successfully
    When a user sends a request to "/warehouses/warehouse" to create a new warehouse with:
    | name | description | capacity |
    | warehouse10 | a warehouse | 1000 |
    Then the response status code is 200
    And the response body contains the details of the created warehouse