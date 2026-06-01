package practise.responseValidation;

import static io.restassured.RestAssured.*;

import java.util.List;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class VerifyData_complexJsonxpath {

	@Test
	public void sampleTest() {
		//Get all projects based on paginated(page num)
				Response responseBody = given()
				 .get("http://49.249.28.218:8091/projects-paginated");
				
				// responseBody.then().log().all();
				 
		List<String> list =  JsonPath.read(responseBody.asString(), "content[*].projectName");
		System.out.println(list);
		
		// ONE WAY OF ASSERTION
		 
//		  List<String> list1 = JsonPath.read(responseBody.asString(),"content[*].[?(@.projectName=='Project2')].projectId"); 
//		  String actualProjId =list1.get(0);
//		  
//		  Assert.assertEquals(actualProjId, "NH_PROJ_002");
		 
		
		/*DIRECT ASSERTION
		 * 
		 * responseBody.then().assertThat()
		 * .body("content.find { it.projectId == 'NH_PROJ_002' }.projectName",
		 * Matchers.equalTo("Project2"));
		 */
		
		/*
		 * List<String> projIdlist = responseBody.jsonPath().
		 * getList("content.findAll { it.projectName == 'Project2' }.projectId"); String
		 * actualProjId =projIdlist.get(0); Assert.assertEquals(actualProjId,
		 * "NH_PROJ_002");
		 */
	}
}
