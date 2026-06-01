package practise;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class SampleTestUsingMtdChainingTest {

		
		@Test
		public void getReqTest() {
			get("https://api.escuelajs.co/api/v1/categories")
			.then().log().all();
//			System.out.println(resp.prettyPrint());
		}


}
