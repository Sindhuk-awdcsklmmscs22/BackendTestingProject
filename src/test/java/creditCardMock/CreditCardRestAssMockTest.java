package creditCardMock;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class CreditCardRestAssMockTest {

	@Test
	public void sampleTest() {
		JSONObject obj = new JSONObject();
		obj.put("creditcard", "1234567891235");
		obj.put("cvv", "123");
		obj.put("cardName", "Chinnu");
		
		given()
			.contentType(ContentType.JSON)
			.body(obj)
		.when()
			.post("http://localhost:8889/credit-card")
		.then()
			.log().all();
	}
}
