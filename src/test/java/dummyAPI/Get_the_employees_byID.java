package dummyAPI;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Get_the_employees_byID {
	@Test
	public void getEmployeeId() {
    //pre-conditions
		RestAssured.given()
		
		//HTTP Method
		.when()
		   .get("https://dummy.restapiexample.com/api/v1/employee/18")
		   
	   
		   //Response
		   .then()
		     .statusCode(200)
		         .log().all();
	}

}