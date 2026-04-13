package dummyAPI;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Get_the_employees {

	@Test
	public void GetEmployee() throws InterruptedException {
    //pre_conditions
		System.out.println("Waiting for server cooldown...");
	    Thread.sleep(2000);
		RestAssured.given()
		
		
		//HTTP Method
		.when()
		   .get("https://dummy.restapiexample.com/api/v1/employees")
		   
		   
		   //Response
		   .then()
		     .statusCode(200)
		         .log().all();
	}

}