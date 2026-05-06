package ReqSpecification;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class ReqSpeRestFul1

{
	RequestSpecification rs;
	ResponseSpecification resspec;
	public void postReq()
	{
		
		rs = new RequestSpecBuilder()
				.setBaseUri("https://api.restful-api.dev")
				.setBasePath("/register")
				.setContentType(ContentType.JSON)
				.build();
		resspec = new ResponseSpecBuilder()
				.expectStatusCode(200)
				.expectContentType(ContentType.JSON)
				.build();	
	}
}