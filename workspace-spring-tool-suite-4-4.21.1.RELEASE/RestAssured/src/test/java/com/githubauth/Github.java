package com.githubauth;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class Github {

	
	@Test
	public void gitdemo() {
		JSONObject jsobj = new JSONObject();
		jsobj.put("name", "Auth");
		jsobj.put("description", "This is your first repo!");
		jsobj.put("homepage", "https://github.com");
		jsobj.put("private", "false");
		jsobj.put("is_template", "true");
		
		given().auth().oauth2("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").header("Content-Type", "application/JSON")
		.body(jsobj.toJSONString()).when().post("https://api.github.com/user/repos").then().statusCode(201).log().all();
		
		
	}
}
