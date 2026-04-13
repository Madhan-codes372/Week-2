package AutomationExe;
import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class UpdateUserDetails {
	@Test
    public void createAccount() {
	RestAssured.given().contentType("application/x-www-form-urlencoded")
    
	.formParam("name", "Automation Senior Tester")
    .formParam("email", "madh@1oo23@gmail.com")
    .formParam("password", "SecurePass123!")
    .formParam("title", "Mr")
    .formParam("birth_date", "15")
    .formParam("birth_month", "August")
    .formParam("birth_year", "1995")
    .formParam("firstname", "Auto")
    .formParam("lastname", "Tester")
    .formParam("company", "Tech Corp")
    .formParam("address1", "123 Main Street")
    .formParam("address2", "Suite 100")
    .formParam("country", "United States")
    .formParam("zipcode", "10001")
    .formParam("state", "New York")
    .formParam("city", "New York")
    .formParam("mobile_number", "0987654321")
    .when()
    .put("https://automationexercise.com/api/updateAccount")

    .then()
    .log().all()
    .statusCode(200); 
	}
}
