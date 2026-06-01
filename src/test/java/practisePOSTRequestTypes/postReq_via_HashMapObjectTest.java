package practisePOSTRequestTypes;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

public class postReq_via_HashMapObjectTest {

	@Test
	public void postDataToServer() {
		
		HashMap<String, Object> map = new HashMap<String, Object>();
		
		map.put("createdBy", "KAI");
		map.put("projectName", "Proj-Z1");
		map.put("status", "Created");
		map.put("teamSize", 0);
		
		given()
		  .contentType(ContentType.JSON)
		  .body(map)
		.when().post("http://49.249.28.218:8091/addProject")
		.then()
		  .log().all()
		  .assertThat().statusCode(201);
	}
}
