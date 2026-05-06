import Pet.PetPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
public class SerelizationDemo 
{
	
	PetPojo pet = new PetPojo();

	@Test
	public void validPostRequest()
	{
	
		pet.setRole("admin");
		pet.setName("Jane Doe");
		pet.setEmail("jane@example.com");
		
		given()
		.contentType(ContentType.JSON)
		.body("")
		.when()
		.post("https://reqres.in/api/test-suite/collections/users/records")
		.then()
		.statusCode(200)
		.log()
		.all();		
	}	
	
	@Test
	public void voidPostReqDeserilization()
	{
		Response response = 
				given()
				.when()
				.get("https://reqres.in/api/test-suite/collections/users/records");

		pet=response.as(PetPojo.class);
		
		System.out.println(pet.getRole());
		System.out.println(pet.getName());
		System.out.println(pet.getEmail());

	}
}