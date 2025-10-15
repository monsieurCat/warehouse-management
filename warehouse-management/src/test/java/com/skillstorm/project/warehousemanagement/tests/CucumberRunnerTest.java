package com.skillstorm.project.warehousemanagement.tests;

import io.cucumber.testng.CucumberOptions;
import io.restassured.response.ValidatableResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.skillstorm.project.warehousemanagement"},
    plugin = {"pretty", "html:target/cucumber-reports.html"},
    tags = "@findWarehouses"
)
public class CucumberRunnerTest extends AbstractTestNGSpringContextTests {
}

