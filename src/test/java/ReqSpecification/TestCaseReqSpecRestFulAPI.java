package ReqSpecification;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class TestCaseReqSpecRestFulAPI extends ReqSpeRestFulAPI
{
	@Test
	public void validPostRequest()
	{
		reqSpe();		
		String body = "{\r\n"
				+ "  \"name\": \"Apple MacBook Pro 16\",\r\n"
				+ "  \"data\": {\r\n"
				+ "    \"year\": 2019,\r\n"
				+ "    \"price\": 1849.99,\r\n"
				+ "    \"CPU model\": \"Intel Core i9\",\r\n"
				+ "    \"Hard disk size\": \"1 TB\"\r\n"
				+ "  }\r\n"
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
		.statusCode(200);		
	}
@Test
	public void validResSpecification()
	{		reqSpe();		
			String body = "{\r\n"
		+ "  \"name\": \"Apple MacBook Pro 16\",\r\n"
		+ "  \"data\": {\r\n"
		+ "    \"year\": 2019,\r\n"
		+ "    \"price\": 1849.99,\r\n"
		+ "    \"CPU model\": \"Intel Core i9\",\r\n"
		+ "    \"Hard disk size\": \"1 TB\"\r\n"
		+ "  }\r\n"
		+ "}";
			given()
	        .header("x-api-key", "eb7da6ab-3684-4a69-b8e8-65c3007287dd")
			.spec(rs)
			.body(body)
			.when()
			.post()
			.then()
			.spec(resspec)
			.log()
			.all();
	}
}