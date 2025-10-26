package com.Trello;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class Trello {
//https://api.trello.com/1/boards/?name={name}&key=APIKey&token=APIToken
	String responseid;
	@Test (enabled =true, priority = 0)
	public void trello() {
		 Response Demo = given().queryParam("name","Kumar").queryParam("key", "206f3de1443e6cadfbbdda0cf0fd64f4")
		.queryParam("token", "ATTA41d877c8cab13dea3baab62a80fb5b126444da8a6dfce621bacfaab340c102f95C6BFA7D")
		.header("Content-Type","application/JSON")
		.when().post("https://api.trello.com/1/boards/")
		.then().contentType(ContentType.JSON).statusCode(200)
		.extract().response();
		 
		 String var = Demo.asString();
		 JsonPath js = new JsonPath(var);
		 responseid = js.get("id");
		 System.out.println(responseid);
	}
	@Test(enabled = false)
	public void deleteBoard() {
		// id 6627538ae0aac9afdb2b7c09
		//https://api.trello.com/1/boards/{id}?key=APIKey&token=APIToken
		given().queryParam("key", "206f3de1443e6cadfbbdda0cf0fd64f4")
		.queryParam("token", "ATTA41d877c8cab13dea3baab62a80fb5b126444da8a6dfce621bacfaab340c102f95C6BFA7D")
		.header("Content-Type","application/JSON")
		.when().delete("https://api.trello.com/1/boards/6627538ae0aac9afdb2b7c09")
		.then().contentType(ContentType.JSON).statusCode(200).log().all();	
		}
	  @Test(enabled = true,priority = 1)
	  public void getABoard() {
		  //https://api.trello.com/1/boards/{id}?key=APIKey&token=APIToken'
		     given().queryParam("key", "206f3de1443e6cadfbbdda0cf0fd64f4")
			.queryParam("token", "ATTA41d877c8cab13dea3baab62a80fb5b126444da8a6dfce621bacfaab340c102f95C6BFA7D")
			.header("Content-Type","application/JSON")
			.when().get("https://api.trello.com/1/boards/"+responseid)
			.then().contentType(ContentType.JSON).statusCode(200).log().all();
		     //.then.log().all();
	  }
}
