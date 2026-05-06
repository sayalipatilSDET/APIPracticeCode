import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.*;

import org.springframework.http.StreamingHttpOutputMessage.Body;

import io.restassured.response.Response; 

public class Practice 
{
	@Test
	public void validGetRequest()
	{
		given()
		.contentType(ContentType.JSON)
		.when()
		.get("https://petstore.swagger.io/v2/pet/13")
		.then()
		.statusCode(200)
		.time(lessThan(3000L))
		.contentType("application/json");
		}
	
	@Test
	public void validPostRequest()
	{
	Response response=	given()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"petId\": 0,\r\n"
				+ "  \"quantity\": 0,\r\n"
				+ "  \"shipDate\": \"2026-04-07T11:40:47.473Z\",\r\n"
				+ "  \"status\": \"placed\",\r\n"
				+ "  \"complete\": true\r\n"
				+ "}")
		.when()
		.post("https://petstore.swagger.io/v2/store/order");
		response
		.then()
		.statusCode(200)
		.body("id", notNullValue())
		.body("status", equalTo("placed"));
		long orderID=response.jsonPath().getLong("id");
		System.out.println("Extracted ID is: " + orderID);
		response.prettyPrint();
		}
	@Test
	public void validPutRequest()
	{
		given()
		.body("{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"category\": {\r\n"
				+ "    \"id\": 0,\r\n"
				+ "    \"name\": \"Shonaa\"\r\n"
				+ "  },\r\n"
				+ "  \"name\": \"Shonaa\",\r\n"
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
		.contentType(ContentType.JSON)
		.when()
		.put("https://petstore.swagger.io/v2/pet")
		.then()
		.statusCode(200)
		.body("name", equalTo("Shonaa"));
	}
	@Test
	public void deleteRequestUsingPetID()
	{
		 given()
		.header("api-key", "special-key")
		.contentType(ContentType.JSON)
		.when()
		.delete("https://petstore.swagger.io/v2/pet/13")
		.then()
		.statusCode(200);
		 
		 //Confirm Deletion with GET
		 given()
		 .contentType(ContentType.JSON)
		 .when()
		 .get("https://petstore.swagger.io/v2/pet/13")
		 .then()
		 .log()
		 .all()
		 .statusCode(404);	
		
//		int statusCode = response.getStatusCode();
//		if(statusCode==200)
//		{
//			System.out.println("Delete Successfull");
//		}
//		else
//		{
//			System.out.println("Delete failed: " +statusCode);
//		}
}
	@Test
	public void findPetsByStatus()
	{
		Response response = given()
		.contentType(ContentType.JSON)
		.when()
		.get("https://petstore.swagger.io/v2/pet/findByStatus?status=available");
	response 	.then()
		.log()
		.all()
		.statusCode(200)
		.body("status", everyItem(equalTo("available")));
	
	}
}
		