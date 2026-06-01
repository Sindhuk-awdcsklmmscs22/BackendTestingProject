package authtest;

import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class DigestiveAuth {
	
	@Test
	public void sampletest() {
		given()
		  .auth().digest("rmgyantra", "rmgy@9999")
		  .log().all()
		.when()
		  .get("http://49.249.29.5:8091/login")
		.then()
		  .log().all();
	}
}
