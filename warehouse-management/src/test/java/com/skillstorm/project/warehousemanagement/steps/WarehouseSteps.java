package com.skillstorm.project.warehousemanagement.steps;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;
import java.util.Map;

import org.springframework.boot.test.web.server.LocalServerPort;

import com.skillstorm.project.warehousemanagement.models.Warehouse;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class WarehouseSteps {

    @LocalServerPort
    private int port;
    private RequestSpecification request;
    private Response response;

    @Given("the service is running")
    public void theServiceIsRunning() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
        request = RestAssured.given().contentType(ContentType.JSON);
    }

    @When("a user sends a request to {string} to create a new warehouse with:")
    public void aUserCreatesANewWarehouseWith(String endpoint, DataTable dataTable) {
        List<Map<String, String>> warehousesData = dataTable.asMaps(String.class, String.class);
        Map<String, String> data = warehousesData.get(0);
        Warehouse warehouse = new Warehouse(
            data.get("name"),
            data.get("description"),
            Integer.parseInt(data.get("capacity"))
        );

        response = request.body(warehouse).post(endpoint);
    }

    @Then("the response status code is {int}")
    public void theResponseStatusCodeIs(int statusCode) {
        response.then().statusCode(statusCode);
    }

    @And("the response body contains the details of the created warehouse")
    public void theResponseBodyContainsTheDetailsOfTheCreatedWarehouse() {
        Warehouse createdWarehouse = response.as(Warehouse.class);
        assertNotNull(createdWarehouse.getId(), "The created warehouse should have an ID");
    }
}
