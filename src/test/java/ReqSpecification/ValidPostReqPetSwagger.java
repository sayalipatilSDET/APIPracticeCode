package ReqSpecification;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
public class ValidPostReqPetSwagger extends ReqSpecification

{
	@Test
	public void validPostReq()
	{		
	reqSpe();
	String body = "{ \"id\":101, \"name\":\"Dog\", \"status\":\"available\" }";

		given()
		.spec(rs)
		.body(body)
		.when()
		.post()
		.then()
		.log()
		.all().statusCode(200);
	}
	
	@Test
	public void validPostReqwithResSpec()
	{
		reqSpe();
		String body = "{ \"id\":101, \"name\":\"Dog\", \"status\":\"available\" }";
	 given()
	 .spec(rs)
	 .body(body)
	 .when()
	 .then()
	 .spec(resspe)
	 .log()
	 .all();
	}
}