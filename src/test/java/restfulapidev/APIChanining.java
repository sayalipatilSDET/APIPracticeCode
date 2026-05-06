package restfulapidev;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class APIChanining 
{
	static String orderID;
	
	@Test(priority=1)
	public void valiPostRequest()
	{
		
		Response res = given()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"id\": \"7\",\r\n"
				+ "  \"name\": \"Apple MacBook Pro 16\",\r\n"
				+ "  \"data\": {\r\n"
				+ "    \"year\": 2019,\r\n"
				+ "    \"price\": 1849.99,\r\n"
				+ "    \"CPU model\": \"Intel Core i9\",\r\n"
				+ "    \"Hard disk size\": \"1 TB\"\r\n"
				+ "  },\r\n"
				+ "  \"createdAt\": \"2022-11-21T20:06:23.986Z\"\r\n"
				+ "}")
		.when()
		.post("https://api.restful-api.dev/objects")
		.then()
		.statusCode(200)
		.log()
		.all()
		.extract()
		.response();	
	
	orderID = res.jsonPath().getString("id");
	
	System.out.println("Order ID is: " + orderID);
	}
	
	@Test(priority=2)
	public void validGetRequest()
	{		
		given()
		.when()
		.get("https://api.restful-api.dev/objects/" + orderID)
		.then()
		.statusCode(200)
		.log()
		.all();
	}
}
