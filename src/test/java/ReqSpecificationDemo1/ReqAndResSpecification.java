package ReqSpecificationDemo1;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class ReqAndResSpecification 
{
	static RequestSpecification reqspec;
	static ResponseSpecification resspec;
	
	public static void requestSpecificationBuilder()
	{
		reqspec =  new RequestSpecBuilder()
				.setBaseUri("https://petstore.swagger.io")
				.setBasePath("/v2/pet")
				.setContentType(ContentType.JSON)
				.build();
		
		resspec = new ResponseSpecBuilder()
				.expectStatusCode(200)
				.expectContentType(ContentType.JSON)
				.build();	
	}
}