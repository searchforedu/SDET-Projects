package com.simplebooksapi;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
public class SimpleBookAPI {
	//"accessToken": "8e1f4e5f316874a34972285f0f046b88b1ffd72cbda6ed738454dd40c6b5129e"
	String accessToken ="8e1f4e5f316874a34972285f0f046b88b1ffd72cbda6ed738454dd40c6b5129e"; 
	@Test(enabled =false)
	public void getbookStatus() {
		given().get("https://simple-books-api.glitch.me/status").then().statusCode(200).log().all();
	}
    @Test(enabled =false)
    public void ListOfBooks() {
		given().get("https://simple-books-api.glitch.me/books").then().statusCode(200).log().all();

    }
	@Test(enabled =false)
	public void GetASinglebook() {
		given().get("https://simple-books-api.glitch.me/5").then().statusCode(200).log().all();

	}
	@Test(enabled =false)
	public void apiAuthentication() {
		JSONObject apiauth = new JSONObject();
		apiauth.put("clientName", "Harry");
		apiauth.put("clientEmail", "harry74222432@example.com");
		
		given().body(apiauth.toJSONString())
		.header("Content-Type","application/JSON").when().post("https://simple-books-api.glitch.me/api-clients/")
		.then().log().all();
	}
	
	@Test(enabled =false)
	public void submitOrder() {
		JSONObject subvar = new JSONObject();                                                                                                                                                       
		subvar.put("bookId", 1);
		subvar.put("customerName", "John");
		given().header("Authorization","Bearer " + accessToken).contentType(ContentType.JSON).body(subvar.toJSONString())
		.when().post("https://simple-books-api.glitch.me/orders/").then().log().all();
	}
	@Test(enabled = false)
	public void getallOrders() {
		//JSONObject allordervar = new JSONObject();
		given().header("Authorization","Bearer " + accessToken).contentType(ContentType.JSON)
		.when().get("https://simple-books-api.glitch.me/orders/").then().log().all();
	}
	@Test(enabled = false)
	public void getAOrder() {
		given().header("Authorization","Bearer " + accessToken).contentType(ContentType.JSON)
		.when().get("https://simple-books-api.glitch.me/orders/V0P_gLJYCKNl7GryvhFgM").then().log().all();
	}
	@Test(enabled = false)
	public void upadateAnOrder() {
		JSONObject UpdateVar = new JSONObject();
		UpdateVar.put("customerName", "John");
		given().header("Authorization","Bearer " + accessToken).contentType(ContentType.JSON).body(UpdateVar.toJSONString())
		.when().patch("https://simple-books-api.glitch.me/orders/V0P_gLJYCKNl7GryvhFgM").then().log().all();
		
	}
	@Test(enabled = true)
	public void deleteOrder() {
		given().header("Authorization","Bearer " + accessToken)
		.when().delete("https://simple-books-api.glitch.me/orders/V0P_gLJYCKNl7GryvhFgM").then().log().all();
	}
}
