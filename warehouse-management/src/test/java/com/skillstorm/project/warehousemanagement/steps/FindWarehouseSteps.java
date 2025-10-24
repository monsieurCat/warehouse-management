package com.skillstorm.project.warehousemanagement.steps;

import com.skillstorm.project.warehousemanagement.models.Warehouse;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import org.springframework.boot.test.web.server.LocalServerPort;

import static org.hamcrest.Matchers.*;

public class FindWarehouseSteps {

    @LocalServerPort
    private int port;
    private RequestSpecification request;
    private Response response;

    // Use to store data needed across steps
    private static Warehouse testWarehouse;

    @Before("@findWarehouses")
    public void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
        request = RestAssured.given().contentType(ContentType.JSON);

        // Ensure a clean state for the tests
        testWarehouse = null;
    }
    
    // --- GIVEN steps ---
    
    @Given("the application is running")
    public void theApplicationIsRunning() {
    }

    @Given("a warehouse with ID {int} exists")
    public void aWarehouseWithIDExists(int id) {
    }

    @Given("a warehouse named {string} exists")
    public void aWarehouseNamedExists(String name) {
    }
    
    // --- WHEN steps ---
    
    @When("I make a GET request to {string}")
    public void iMakeAGETRequestTo(String endpoint) {
        response = request.when().get(endpoint);
    }
    
    // --- THEN steps ---
    
    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int statusCode) {
        response.then().statusCode(statusCode);
    }
    
    @Then("the response body should be a list of warehouses")
    public void theResponseBodyShouldBeAListOfWarehouses() {
        response.then().body("$", hasSize(greaterThanOrEqualTo(2)));
        response.then().body("$", everyItem(hasKey("id")));
        response.then().body("$", everyItem(hasKey("name")));
        response.then().body("$", everyItem(hasKey("currentCapacity")));
        response.then().body("$", everyItem(hasKey("maxCapacity")));
    }
    
    @Then("the response body should contain the warehouse with ID {int}")
    public void theResponseBodyShouldContainTheWarehouseWithID(int id) {
        response.then().body("id", equalTo(id));
    }
    
    @Then("the response body should contain the warehouse named {string}")
    public void theResponseBodyShouldContainTheWarehouseNamed(String name) {
        response.then().body("name", equalTo(name));
    }

    @Then("the response body should be empty")
    public void theResponseBodyShouldBeEmpty() {
        response.then().body(is(""));
    }
}

