package practisePOSTRequestTypes;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class postReq_via_JSonObjectTest {

	@Test
	public void postDataToServer() {
		
		JSONObject jsonObj = new JSONObject();
		
		jsonObj.put("createdBy", "KAI");
		jsonObj.put("projectName", "Proj-Z");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", 0);
		
		given()
		  .contentType(ContentType.JSON)
		  .body(jsonObj)
		.when().post("http://49.249.28.218:8091/addProject")
		.then()
		  .log().all()
		  .assertThat().statusCode(201);
	}
}
