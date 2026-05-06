package ReqSpecification;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class ReqSpeRestFulAPI 
{
	RequestSpecification rs;
	ResponseSpecification resspec;
	public void reqSpe()
	{
		rs= new RequestSpecBuilder()
				.setBaseUri("https://api.restful-api.dev/")
				.setBasePath("collections/products/objects")
				.setContentType(ContentType.JSON)
				.build();
		
		resspec = new ResponseSpecBuilder()
				.expectStatusCode(200)
				.expectContentType(ContentType.JSON)
				.build();	
	}
}