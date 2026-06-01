package requestChaining;

import java.util.Random;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.EmployeePojo;
import pojoclass.utility.ProjectPojo;

public class Scenario_2_AddEmployeeToProject {
	
	@Test
	public void addEmployeeToProject() {
	
		Random random = new Random();
		int randomNum = random.nextInt(1000);
		
//		//API-1 ===> add a project inside server
		ProjectPojo pObj = new ProjectPojo("Rolex_"+randomNum, "Created", "SK", 0);
		
		 Response resp = given().contentType(ContentType.JSON).body(pObj)
				  .when().post("http://49.249.28.218:8091/addProject");
		 
		 resp.then().log().all()
		 .assertThat().statusCode(201);
		 
		 //capture project name from the response
			String projectName = resp.jsonPath().get("projectName");
			System.out.println(projectName);
			
//		 //API-2 ===> add employee to same project
		EmployeePojo emp = new EmployeePojo("QA Engineer", "11/02/1998", "xyzabc12@gmail.com", "Sunshine"+randomNum, 2.3, "9292401210", projectName, "ROLE_EMPLOYEE", "Shine"+randomNum);
		
		Response resp1 = given().contentType(ContentType.JSON)
		   .body(emp)
		 .when()
		   .post("http://49.249.28.218:8091/employees");
		 resp1.then().assertThat().statusCode(201)
			.log().all();
		
		String empId = resp1.jsonPath().get("employeeId");
		System.out.println(empId);
	}
}
