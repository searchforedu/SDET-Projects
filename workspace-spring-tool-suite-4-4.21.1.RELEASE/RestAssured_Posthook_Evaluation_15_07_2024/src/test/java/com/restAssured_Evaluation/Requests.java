package com.restAssured_Evaluation;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public class Requests {

	
	String baseUrl = "https://posthook-api.mock.beeceptor.com";
	//8e3aa909-fb84-4495-944d-a4c192defe66
	
	@Test(enabled = false)
	public void Schedule_a_hook() {
		//given() is the predefined method which is starting point of restAssured
		// when() when method is the define the nex steps
		// post is the http resquest type
		// baseUrl is given by the docs
		// /v1/hooks this is the end points
		// then and status code is assert the actual response code and expected response code 
		// log().all() it should be display the response body
  		given().when().post(baseUrl+"/v1/hooks").then().statusCode(200).log().all();
		
	}
	@Test(enabled = false)
	public void Get_hooks() {
		
		given().when().get(baseUrl+"/v1/hooks").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void Get_a_hook_by_ID() {
		
		given().when().get(baseUrl+"/v1/hooks/8e3aa909-fb84-4495-944d-a4c192defe66").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void Update_a_book() {
		///v1/projects/
		
		// when we need send the body that time we have to create the instance of JSONObject()
		// header is given by docs
		// content type is JSON because i am performing the send body type is JSON Format
		JSONObject update = new JSONObject();
		
		update.put("name", "updated-project");
		update.put("domain", "api.example.com");
		update.put("headerAuthorization", "");
		update.put("minRetries", 1);
		update.put("retryDelaySecs", 5);
		
		given().header("Content-Type","application/json").contentType(ContentType.JSON).body(update.toJSONString()).
		when().put(baseUrl+"/v1/projects/").then().statusCode(200).log().all();
		
	}
	@Test(enabled = true)
	public void delete_a_book_by_Id() {
		given().when().delete(baseUrl+"/v1/hooks/8e3aa909-fb84-4495-944d-a4c192defe66").then().statusCode(200).log().all();
		
	}
}
