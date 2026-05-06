package restfulapidev;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class RestFullAPIsede 
{
	SerilizationAndDeserilizationPojoForRestFulAPI sd= new SerilizationAndDeserilizationPojoForRestFulAPI ();

	@Test
	public void serilization()
	{
		sd.setName("Apple MacBook Pro 16");
		sd.setYear(2019);
		sd.setHarddisksize("1 TB");
		sd.setCpumodel("Intel Core i9");
		sd.setPrice(1849.99);		
	
		given()		
		.header("x-api-key", "eb7da6ab-3684-4a69-b8e8-65c3007287dd")
		.contentType(ContentType.JSON)
		.body(sd)
		.when()
		.post("https://api.restful-api.dev/collections/products/objects")
		.then()
		.statusCode(200)
		.log()
		.all();
	}
	
	@Test
	public void deserilization()
	{
		Response response = 
				given()
				.header("x-api-key", "eb7da6ab-3684-4a69-b8e8-65c3007287dd")
				.when()
				.get("https://api.restful-api.dev/collections/products/objects");
		SerilizationAndDeserilizationPojoForRestFulAPI[] data =
	            response.as(SerilizationAndDeserilizationPojoForRestFulAPI[].class);	
		
		
		 for(SerilizationAndDeserilizationPojoForRestFulAPI sd : data)
		 {
		System.out.println("Name: " + sd.getName());
						System.out.println("Model num: " + sd.getCpumodel());
				
		 }
				
				
	}
}
