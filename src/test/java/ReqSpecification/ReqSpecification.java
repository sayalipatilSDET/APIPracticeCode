package ReqSpecification;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class ReqSpecification
{
static RequestSpecification rs;
static ResponseSpecification resspe;
	
	public static void reqSpe()
	{
		rs = new RequestSpecBuilder()
				.setBaseUri("https://petstore.swagger.io/")
				.setBasePath("v2/pet")
				.setContentType(ContentType.JSON)
				.build();
		
		resspe = new ResponseSpecBuilder()
				.expectStatusCode(200)
				.expectContentType(ContentType.JSON)
				.build();		
	}
}