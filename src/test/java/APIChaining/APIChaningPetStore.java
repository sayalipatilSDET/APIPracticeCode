package APIChaining;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class APIChaningPetStore 
{
	static int petID;

	@Test(priority=1)
	public void validPetRequest()
	{
        petID = (int)(Math.random() * 100000);

		Response res = 		
		given()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"id\": " + petID + ",\r\n"
				+ "  \"category\": {\r\n"
				+ "    \"id\": 1,\r\n"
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
				+ "}")
		.when()
		.post("https://petstore.swagger.io/v2/pet")
		.then()
		.statusCode(200)
		.log()
		.all().extract().response();
		
		petID = res.jsonPath().getInt("id");
		System.out.println("Created Pet ID: " + petID);
	}
	@Test(priority=2)
	public void getValidRequest()
	{
		given()
		.when()
		.get("https://petstore.swagger.io/v2/pet/" + petID)
		.then()
		.statusCode(200)
		.log()
		.all();		
	}
}