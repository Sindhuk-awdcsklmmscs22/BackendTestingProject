package practise.responseValidation;

import static io.restassured.RestAssured.*;

import java.util.concurrent.TimeUnit;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class VerifyResponseTimeTest2 {
	
	@Test
	public void verifyResponseTime() {
		Response resp = given().
		get("http://49.249.28.218:8091/projects");
		
		resp.then().log().all();
		
		long responseTime = resp.time();
		long responseTimeInSec = resp.timeIn(TimeUnit.SECONDS);
		System.out.println(responseTime);
		System.out.println(responseTimeInSec);
		
		resp.then().assertThat().time(Matchers.lessThan(900L));
		resp.then().assertThat().time(Matchers.greaterThan(300L));
		
		resp.then().assertThat().time(Matchers.both(Matchers.lessThan(900L)).and(Matchers.greaterThan(300L)));
	}
}
