package AutomationExe;
import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class CreateAccount {
	@Test
    public void createAccount() {
	RestAssured.given().contentType("application/x-www-form-urlencoded")
    
    .formParam("name", "Automation Tester")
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
    .formParam("mobile_number", "1234567890")

    .when()
    .post("https://automationexercise.com/api/createAccount")

    .then()
    .log().all()
    .statusCode(201); 
	}
}
