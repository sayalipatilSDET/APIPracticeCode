package restfulapiPojo;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ValidUserRegistration 
{
	PojoForUserRegistration pojo = new PojoForUserRegistration();
	String token;
	
	@Test
	public void validUserRegistration()
	{
		
		pojo.setEmail("um@gmail.com");
		pojo.setPassword("um@1611");
		pojo.setName("um");
		
	Response response = given()
	.when()
	.header("x-api-key", "eb7da6ab-3684-4a69-b8e8-65c3007287dd")
	.contentType(ContentType.JSON)
	.body(pojo)
	.post("https://api.restful-api.dev/register");
		
	response
	.then()
	.log()
	.all()
	.statusCode(200);
		
		token = response.jsonPath().getString("token");
		System.out.println("Token: " + token);
	}
	
	@Test(dependsOnMethods = "validUserRegistration")
	public void getValidResponse()
	{
		given()
		.when()
		.header("x-api-key", "eb7da6ab-3684-4a69-b8e8-65c3007287dd")
		.queryParam("auth-type","jwt")
		.header("Authorization", "Bearer " + token)
		.when()
		.get("https://api.restful-api.dev/objects")
		.then()
		.log()
		.all()
		.statusCode(200);
}
}