package requestChaining;

import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Scenario_4_CreateOrder_Nimbbl_MicroWebservices {
	
	@Test
	public void scenario4() {
		//base url : https://api.nimbbl.tech
		
		//Authorization POST Request
System.out.println("******************************Authorization POST Request******************************");
		String baseUrl = "https://api.nimbbl.tech";
		
		String acessKey = "access_key_pKx7rWVgVpbXQvq2";
		String accessSecret = "access_secret_DX3w55VKAkXbx7aB";
		
		String authRequestBody = "{\"access_key\": \""+acessKey+"\",\"access_secret\": \""+accessSecret+"\"}";
		
		Response authResponseBody = given()
									   .contentType(ContentType.JSON)
									   .body(authRequestBody)
									   .post(baseUrl+"/api/v3/generate-token");
						authResponseBody.then()
									.assertThat().statusCode(200)
									.log().all();
						String bearertoken = authResponseBody.jsonPath().get("token");
						//System.out.println(bearertoken);
						
System.out.println("******************************Create an Order POST Request******************************");
		//Create an Order POST Request
						
	}

}
