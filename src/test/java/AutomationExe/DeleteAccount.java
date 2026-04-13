package AutomationExe;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
public class DeleteAccount {
	
	@Test
    public void deleteUserByEmail() {

		RestAssured.given()
		.formParam("email", "madh@1oo23@gmail.com")
		.formParam("password", "SecurePass123!")
		
		
		.when()
		.delete("https://automationexercise.com/api/deleteAccount")
		
		
		.then()
		.statusCode(200).log()
		.all();
	}
}
