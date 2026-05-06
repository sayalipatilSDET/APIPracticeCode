package Pet;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetSwaggerforSerilizationAndDeserilization
{
	SerilizationAndDeseriliationDemoPojo saddp= new SerilizationAndDeseriliationDemoPojo();
	
@Test
public void validPostRequestSerilization()
{
	saddp.setId(1310);
	saddp.setPetId(10);
	saddp.setQuantity(2);
	saddp.setShipDate("2026-04-15T09:36:28.095Z");
	saddp.setStatus("placed");
	saddp.setComplete(true);
	
given()
.contentType(ContentType.JSON)
.body(saddp)
.when()
.post("https://petstore.swagger.io/v2/store/order")
.then()
.statusCode(200)
.log()
.all();
}
@Test
public void validPostRequestDeserilization()
{
	Response response=
			given()
			.when()
			.get("https://petstore.swagger.io/v2/store/order/1310");
			saddp=response.as(SerilizationAndDeseriliationDemoPojo.class);
			System.out.println("ID: " +saddp.getId());
			System.out.println("PetID: "+saddp.getPetId());
			System.out.println("Quantity: " + saddp.getQuantity());
			System.out.println("ShipDate: " + saddp.getShipDate());
			System.out.println("Status: " + saddp.getStatus());
			System.out.println("Complete: " + saddp.isComplete());
}
}