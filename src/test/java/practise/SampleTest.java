package practise;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class SampleTest {

	@Test
	public void sampleGetRequestTest() {
		
		Response resp = RestAssured.get("https://api.escuelajs.co/api/v1/categories");
		System.out.println(resp.prettyPrint());
	}
}
