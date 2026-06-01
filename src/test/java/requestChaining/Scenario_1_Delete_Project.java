package requestChaining;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.ProjectPojo;

import static io.restassured.RestAssured.*;

import java.util.Random;

public class Scenario_1_Delete_Project {

	@Test
	public void scenario1() {
		
		Random random = new Random();
		int randomNum = random.nextInt(5000);
		
		//API-1 ===> add a project inside server
		ProjectPojo pObj = new ProjectPojo("HellsAngel_"+randomNum, "Created", "tres", 0);
		
		Response responseBody = given()
		  .contentType(ContentType.JSON)
		  .body(pObj)
		.when().post("http://49.249.28.218:8091/addProject");
		
		responseBody.then()
		  .log().all()
		  .assertThat().statusCode(201);
		
		//capture project name from the response
		String projectId = responseBody.jsonPath().get("projectId");
		System.out.println(projectId);
		
		//API-2 ====> delete project
		given()
		 .delete("http://49.249.28.218:8091/project/"+projectId)
		.then()
		  .assertThat().statusCode(204)
		  .log().all();
	}
}
