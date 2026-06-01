package practisePOSTRequestTypes;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.File;

public class postReq_via_JSonFileTest {

	@Test
	public void postDataToServer() {
		
		File fObj = new File("./Project.json");
		
		given()
		  .contentType(ContentType.JSON)
		  .body(fObj)
		.when().post("http://49.249.28.218:8091/addProject")
		.then()
		  .log().all()
		  .assertThat().statusCode(201);
	}
}
