package practise.responseValidation;

import static io.restassured.RestAssured.*;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class VerifyResponseBody_via_JSonPath {
	
	@Test
	public void sampleJSonPathTest() {
		
		//Get all projects based on paginated(page num)
		Response responseBody = given()
		 .get("http://49.249.28.218:8091/projects-paginated");
		
		 responseBody.then().log().all();
		 
		 responseBody.then().assertThat().body("numberOfElements", Matchers.equalTo(2));
		 
		 responseBody.then().assertThat().body("pageable.sort.unsorted", Matchers.equalTo(true));
		 responseBody.then().assertThat().body("content[1].projectName", Matchers.equalTo("Project1"));
		
		int data = responseBody.jsonPath().get("numberOfElements");
		System.out.println(data);
		
		boolean unsortedValue = responseBody.jsonPath().get("pageable.sort.unsorted");
		System.out.println(unsortedValue);
		
		Object projName = responseBody.jsonPath().get("content[1].projectName");
		System.out.println(projName);
		
		Object projNameList = responseBody.jsonPath().get("content.projectName");
		System.out.println(projNameList);
	}
}
