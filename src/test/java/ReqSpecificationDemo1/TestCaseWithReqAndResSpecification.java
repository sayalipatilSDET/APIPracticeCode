package ReqSpecificationDemo1;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class TestCaseWithReqAndResSpecification extends ReqAndResSpecification 
{

	@Test
	public void validPostReq()
	{
		requestSpecificationBuilder();

		String body = "{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"category\": {\r\n"
				+ "    \"id\": 0,\r\n"
				+ "    \"name\": \"string\"\r\n"
				+ "  },\r\n"
				+ "  \"name\": \"doggie\",\r\n"
				+ "  \"photoUrls\": [\r\n"
				+ "    \"string\"\r\n"
				+ "  ],\r\n"
				+ "  \"tags\": [\r\n"
				+ "    {\r\n"
				+ "      \"id\": 0,\r\n"
				+ "      \"name\": \"string\"\r\n"
				+ "    }\r\n"
				+ "  ],\r\n"
				+ "  \"status\": \"available\"\r\n"
				+ "}";

		given()
		.spec(reqspec)
		.body(body)
		.when()
		.post()
		.then()
		.spec(resspec)
		.log()
		.all();	
		}
}