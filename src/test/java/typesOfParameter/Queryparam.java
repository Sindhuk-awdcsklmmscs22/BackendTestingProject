package typesOfParameter;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class Queryparam {
	@Test
	public void sampleTest() {
		given()
			//.pathParam("projectId", "NH_PROJ_063")
		.when()
			//.get("http://49.249.28.218:8091/project?projectId=NH_PROJ_063")
			.get("http://49.249.28.218:8091/project?teamSize=0")
		.then()
			.log().all();
	}
}
