package sederestfulAPI;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class TestCasesForLogin 
{
	restfulapipojoforlogin pojo = new restfulapipojoforlogin();
	String token;
	
	@Test
	public void validPostLoginReq()
	{
		pojo.setEmail("paaaa@test.com");
		pojo.setPassword("paaaa");
		pojo.setName("paaaa");
		pojo.setToken("");
		
		restfulapipojoforlogin res=given()
		.header("x-api-key", "eb7da6ab-3684-4a69-b8e8-65c3007287dd")
		.contentType(ContentType.JSON)
		.body(pojo)
		.when()
		.post("https://api.restful-api.dev/register")
		
		.then()
		.log()
		.all()
		.statusCode(200).extract().as(restfulapipojoforlogin.class);
		token = res.getToken();
}
	
	
	
	@Test(dependsOnMethods="validPostLoginReq")
	public void validGetloginReq()
	{	
		given()
		.header("x-api-key", "eb7da6ab-3684-4a69-b8e8-65c3007287dd")
		.header("Authorization", "Bearer " + token)
		.when()
		.get("https://api.restful-api.dev/collections/products/objects")
		.then()
		.log()
		.all()
		.statusCode(200);
}
}
