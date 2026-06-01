package dataDrivenTesting;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class AddMultipleProjectExcelTest {
	
	//"./testData/addProject.xlsx"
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
		public Object[][] getData() throws Throwable {
			
			ExcelUtility1 elib = new ExcelUtility1("./testData/addProject.xlsx");
			int count = elib.getRowCount("Project");
			
			Object[][] obj = new Object[count][2];
			
			for (int i = 0; i < count; i++) {
				obj[i][0] = elib.getDataFromExcel("Project", i+1, 0);
				obj[i][1] = elib.getDataFromExcel("Project", i+1, 1);
			}
			
			return obj;
	}
}
