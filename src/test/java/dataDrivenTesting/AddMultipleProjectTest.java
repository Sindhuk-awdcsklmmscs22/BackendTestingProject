package dataDrivenTesting;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class AddMultipleProjectTest {
	@Test(dataProvider = "getData")
	public void sampleTest(String projName ,String status) {
 
		String requestBody = "{\r\n"
				+ "  \"createdBy\": \"Kai\",\r\n"
				+ "  \"projectName\": \""+projName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		
		given()
			.contentType(ContentType.JSON)
			.body(requestBody)
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.log().all()
			.assertThat().statusCode(201);
		
	}
		@DataProvider
		public Object[][] getData() {
			Object[][] obj = new Object[3][2];
			
			obj[0][0] = "Emirates12";
			obj[0][1] = "Created";
			obj[1][0] = "Emirates123";
			obj[1][1] = "Created";
			obj[2][0] = "Emirates999";
			obj[2][1] = "Created";
			
			return obj;
	}
}
