package encryption;

import static io.restassured.RestAssured.*;

import java.util.Base64;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class API_Encodedtest {

	@Test
	public void sampleData() {
		Response resp = given()
		  .auth().preemptive().basic("rmgyantra", "rmgy@9999")
		  .log().all()
		.when()
		  .get("http://49.249.28.218:8091/projects");
		
		resp .then()
		   .log().all();
		
		String decodeData = new String(Base64.getDecoder().decode("cm1neWFudHJhOnJtZ3lAOTk5OQ==".getBytes()));
		System.out.println(decodeData);
	}
}
