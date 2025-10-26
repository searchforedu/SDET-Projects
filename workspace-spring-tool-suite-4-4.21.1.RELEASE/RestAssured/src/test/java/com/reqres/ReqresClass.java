package com.reqres;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ReqresClass {

	@Test(enabled =false)
	public void getallUsers() {
		//given().get("https://reqres.in/api/users?page=2").then().statusCode(200).log().all();
		Response response = given().get("https://reqres.in/api/users?page=2");
		int statuscode = response.getStatusCode();
		Assert.assertEquals(statuscode, 200);
	}
    
	@Test(enabled =false)
	public void singleUser() {
		given().get("https://reqres.in/api/users/2").then().statusCode(200).log().all();
	}
	@Test(enabled =false)
	public void singleUserNotfound() {
		given().get("https://reqres.in/api/users/23").then().statusCode(404).log().all();

	}
	@Test(enabled =false)
	public void listofResources() {
		given().get("https://reqres.in/api/unknown").then().statusCode(202).log().all();
	}
	@Test(enabled =false)
	public void SingleResources() {
		given().get("https://reqres.in/api/unknown/2").then().statusCode(202).log().all();
	}
	@Test(enabled =false)
	public void SingleUserResourcesNOtFound() {
		given().get("https://reqres.in/api/unknown/23").then().statusCode(404).log().all();
	}
	//https://reqres.in/api/users
	@Test(enabled =false)
	public void createuser() {
		JSONObject js = new JSONObject();
			js.put("name", "morpheus");
			js.put("job", "leader");
			
			given().body(js.toJSONString()).when().post("https://reqres.in/api/users").then().statusCode(201).log().all();
		
	}
	@Test(enabled = false)
	public void updateUser() {
		JSONObject js1 = new JSONObject();
		js1.put("name", "hari");
		js1.put("job", "TE");
		given().body(js1.toJSONString()).when().put("https://reqres.in/api/users/2").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void patchUpdateUser() {
	JSONObject js2 = new JSONObject();
	js2.put("name", "hariom");
	js2.put("job", "TE");
	given().body(js2.toJSONString()).when().patch("https://reqres.in/api/users/2").then().statusCode(200).log().all();
	}
	@Test(enabled=false)
	public void deleteUser() {
		given().delete("https://reqres.in/api/users/2").then().statusCode(204).log().all();
	}
	@Test(enabled = false)
	public void userregister() {
		JSONObject js3 = new JSONObject();
		js3.put("email","eve.holt@reqres.in");
		js3.put("password", "pistol");
		//given().body(js3.toJSONString()).when().post("https://reqres.in/api/register").then().statusCode(200).log().all();
		//Response response = given().get("https://reqres.in/api/register");
		//int statuscode = response.getStatusCode();
		//Assert.assertEquals(statuscode, 200);
		given().contentType(ContentType.JSON).body(js3.toJSONString()).when().post("https://reqres.in/api/register").then().statusCode(200).log().all();

	}
	@Test(enabled=false)
	public void userRegistrationUnsuccessfull() {
		JSONObject js3 = new JSONObject();
		js3.put("email","Sk72580@reqres.in");
		given().body(js3.toJSONString()).when().post("https://reqres.in/api/register").then().statusCode(400).log().all();

	}
	@Test(enabled=false)
	public void userLoginSuccessfull() {
		JSONObject js4 = new JSONObject();
		js4.put("email","eve.holt@reqres.in");
		js4.put("password", "cityslicka");
		//Response response = given().get("https://reqres.in/api/login");
		//int statuscode = response.getStatusCode();
		//Assert.assertEquals(statuscode, 200);
		//given().body(js4.toJSONString()).when().post("https://reqres.in/api/login").then().log().all();
		given().contentType(ContentType.JSON).body(js4.toJSONString()).when().post("https://reqres.in/api/login").then().statusCode(200).log().all();
	}
	@Test(enabled = true)
	public void userloginUsuccesfull() {
		JSONObject js5 = new JSONObject();
		js5.put("email","peter@klaven");
		given().body(js5.toJSONString()).when().post("https://reqres.in/api/login").then().statusCode(400).log().all();

	}
	@Test(enabled=false)
	public void delayedResponse() {
		given().get("https://reqres.in/api/users?delay=3").then().statusCode(200).log().all();

	}
	
}
