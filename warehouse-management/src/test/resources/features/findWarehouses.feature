@findWarehouses
Feature: Find Warehouse Data
  As a warehouse manager,
  I want to retrieve information about warehouses,
  So that I can view their details.

  Scenario: Find all warehouses
    Given the application is running
    When I make a GET request to "/warehouses"
    Then the response status code should be 200
    And the response body should be a list of warehouses

  Scenario: Find warehouse by ID
    Given the application is running
    And a warehouse with ID 1 exists
    When I make a GET request to "/warehouses/warehouse/1"
    Then the response status code should be 200
    And the response body should contain the warehouse with ID 1
    
  Scenario: Find warehouse by name
    Given the application is running
    And a warehouse named "Main Warehouse" exists
    When I make a GET request to "/warehouses/warehouse/name/warehouse1"
    Then the response status code should be 200
    And the response body should contain the warehouse named "warehouse1"

  Scenario: Attempt to find a non-existent warehouse by ID
    Given the application is running
    When I make a GET request to "/warehouses/warehouse/999"
    Then the response status code should be 404
    And the response body should be empty

  Scenario: Attempt to find a non-existent warehouse by name
    Given the application is running
    When I make a GET request to "/warehouses/warehouse/name/NonExistentWarehouse"
    Then the response status code should be 404
    And the response body should be empty