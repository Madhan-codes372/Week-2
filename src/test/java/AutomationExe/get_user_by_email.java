package AutomationExe;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
public class get_user_by_email {
	
	@Test
    public void getUserByEmail() {

		RestAssured.given()
		.queryParam("email", "madh@1oo23@gmail.com")
		
		
		.when()
		.get("https://automationexercise.com/api/getUserDetailByEmail")
		
		
		.then()
		.statusCode(200).log()
		.all();
	}
}
