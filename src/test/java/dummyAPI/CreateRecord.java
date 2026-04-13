package dummyAPI;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateRecord {

    @Test
    public void createEmployee() throws InterruptedException {
    	Thread.sleep(2000);
        String requestBody = "{\n" +
                "  \"name\": \"tester\",\n" +
                "  \"salary\": \"123\",\n" +
                "  \"age\": \"23\"\n" +
                "}";

        RestAssured.given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            
        .when()
            .post("https://dummy.restapiexample.com/api/v1/create")
            
        .then()
            .statusCode(200)
            .log().all();
    }
}