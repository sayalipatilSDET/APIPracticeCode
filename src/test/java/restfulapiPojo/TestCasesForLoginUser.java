package restfulapiPojo;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class TestCasesForLoginUser 
{
	PojoForUserLogin pojo = new PojoForUserLogin();
	String token;
	
	@Test
	public void validLoginRequest()
	{
		pojo.setEmail("pi@gmail.com");
		pojo.setPassword("sayali@1310");
		
		Response response=	given()
		.header("x-api-key", "eb7da6ab-3684-4a69-b8e8-65c3007287dd")
		.contentType(ContentType.JSON)
		.body(pojo)
		.when()
		.post("https://api.restful-api.dev/login");
		response.then()
		.log()
		.all()
		.statusCode(200);
		
		token = response.jsonPath().getString("token");
		System.out.println("token is: " + token);		
	}
	
	public void validGetRequest()
	{
		given()
		.header("x-api-key", "eb7da6ab-3684-4a69-b8e8-65c3007287dd")
		.header("Authorization", "Bearer " + token)
		.get("https://api.restful-api.dev/object")
		.then()
		.log()
		.all()
		.statusCode(200);
	}
}