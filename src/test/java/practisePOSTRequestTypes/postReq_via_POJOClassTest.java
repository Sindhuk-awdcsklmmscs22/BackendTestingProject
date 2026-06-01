package practisePOSTRequestTypes;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoclass.utility.ProjectPojo;

import static io.restassured.RestAssured.*;

import java.util.Random;

public class postReq_via_POJOClassTest {

	@Test
	public void postDataToServer() {
		
		Random random = new Random();
		int randomNum = random.nextInt(5000);
		
		ProjectPojo pObj = new ProjectPojo("Blaze_"+randomNum, "Created", "Soo", 0);
		
		given()
		  .contentType(ContentType.JSON)
		  .body(pObj)
		.when().post("http://49.249.28.218:8091/addProject")
		.then()
		  .log().all()
		  .assertThat().statusCode(201);
	}
}
