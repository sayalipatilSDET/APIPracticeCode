package ReqSpecification;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class ReqSpecRestFul1Testcase extends ReqSpeRestFul1

{
	@Test
	public void validPostRequest()
	{
	postReq();
	String body = "{\r\n"
			+ "  \"email\": \"sayali@example.com\",\r\n"
			+ "  \"password\": \"patil13\",\r\n"
			+ "  \"name\": \"sayali\"\r\n"
			+ "}";
	given()
	.header("x-api-key", "eb7da6ab-3684-4a69-b8e8-65c3007287dd")
	.spec(rs)
	.body(body)
	.when()
	.post()
	.then()
	.log()
	.all()
.spec(resspec);
	}
}
