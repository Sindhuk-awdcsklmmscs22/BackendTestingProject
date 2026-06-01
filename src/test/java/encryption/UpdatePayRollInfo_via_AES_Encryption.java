package encryption;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class UpdatePayRollInfo_via_AES_Encryption {

	@Test
	public void sampleTest() throws Throwable {
		
		EncrypAndDecryptUtility ed = new EncrypAndDecryptUtility();
		
		String jsonBody = "{ \"employee\": { \"empId\":\"NH_00019\", \"designation\": \"QA\", \"dob\": \"11/01/1991\", \"email\": \"string@gmail.com\", \"empName\": \"Paradise\", \"experience\": 3, \"mobileNo\": \"9876543210\", \"project\": \"Rolex_755\", \"role\": \"ROLE_EMPLOYEE\", \"username\": \"starnger\" }, \"basicPlusVda\": 0, \"hra\": 0, \"insurance\": 54000, \"lta\": 4000, \"lwf\": 0, \"netPay\": 54000, \"payroll_id\": 1, \"pf\": 0, \"pt\": 0, \"stat_bonus\": 0, \"status\": \"Active\" }";
		String reqBody = ed.encrypt(jsonBody, "Ac03tEam@j!tu #1");
		
		Response resp = given()
				.contentType(ContentType.JSON)
		  .body(reqBody)
		.when()
		  .put("http://49.249.28.218:8091/payroll");
		 resp.then().log().all();
		
//		String respBody = ed.decrypt(resp.getBody().asString(), "Ac03tEam@j!tu_#1");
//		System.out.println(respBody);
	}
}
