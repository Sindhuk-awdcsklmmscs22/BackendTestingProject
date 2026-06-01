package typesOfParameter;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class FormparamTest {
	@Test
	public void sampleTest() {
		given()
			.formParam("teamSize", "0")
			.log().all()
		.when()
			//.get("http://49.249.28.218:8091/project?projectId=NH_PROJ_063")
			.post("http://49.249.28.218:8091/project")
		.then()
			.log().all();
	}
}
