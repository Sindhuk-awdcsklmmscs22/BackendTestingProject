package com.sample.crud.withBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class sampleTestForCreateTest {

	@Test
	public void postDataToServer() {
		
		JSONObject jsonObj = new JSONObject();
		
		jsonObj.put("createdBy", "Z");
		jsonObj.put("projectName", "zzzz");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", 0);
		
		given()
		  .contentType(ContentType.JSON)
		  .body(jsonObj)
		.when().post("http://49.249.28.218:8091/addProject")
		.then()
		  .log().all()
		  .assertThat().statusCode(201);
	}
}
