package com.sample.crud.withoutBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class sampleTestForUpdateTest {

	@Test
	public void postDataToServer() {
		
		JSONObject jsonObj = new JSONObject();
		
		jsonObj.put("createdBy", "Z");
		jsonObj.put("projectName", "yyyyxxxx");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", 0);
		
		RequestSpecification reqspec = RestAssured.given();
		reqspec.contentType(ContentType.JSON);
		reqspec.body(jsonObj.toJSONString());
		
		Response resp = reqspec.put("http://49.249.28.218:8091/project/NH_PROJ_341");
		resp.then().log().all();
		resp.then().assertThat().statusCode(200);
	}
}
