package dummyAPI;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Delete_the_Employee_record {
	@Test
	public void DeleteEmployee() {
		//pre-conditions
				RestAssured.given()
			
				//HTTP Method
				.when()
				   .delete("https://dummy.restapiexample.com/api/v1/delete/2")		   
				   
				   //Response
				   .then()
				     .statusCode(200)
				         .log().all();
			}
	}