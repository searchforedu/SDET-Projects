package com.RestAssured_SimpleBookAPI;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class SimpleBookAPI {
	//"accessToken": "cc72f044f0c1b118dfb0023c30efd26b23085346f847912f050ec6e37d3cd72a"
	//"accessToken": "d913c3558321dc33d4f96dfccd910123bbdbe8ccec7c850742b970e00f04f7f0"
	//String accessToken = "cc72f044f0c1b118dfb0023c30efd26b23085346f847912f050ec6e37d3cd72a";
	String accessToken="d913c3558321dc33d4f96dfccd910123bbdbe8ccec7c850742b970e00f04f7f0";
	@Test(enabled = false)
	public void GetStatus() {
		given().when().get("https://simple-books-api.glitch.me/").then().statusCode(200).log().all();
		
	}
	@Test(enabled = false)
	public void Get_Books() {
		given().when().get("https://simple-books-api.glitch.me/books").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void Get_Book_By_id() {
		
		given().when().get("https://simple-books-api.glitch.me/books/1").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void Authenticaton() {
		///api-clients/
		/*{
		   "clientName": "Postman",
		   "clientEmail": "valentin@example.com"
		}*/
		JSONObject findBearerToken = new JSONObject();
		findBearerToken.put("clientName", "Postman");
		findBearerToken.put("clientEmail", "harrr45671656646565@example.com");
		
		given().contentType(ContentType.JSON).body(findBearerToken.toString()).
		when().post("https://simple-books-api.glitch.me/api-clients/").then().log().all();
	}
	@Test(enabled = true)
		public void submit_Order() {
			/*
			 * POST /orders/
                  Authorization: Bearer <YOUR TOKEN>

					{
					  "bookId": 1,
					  "customerName": "John"
					}
								 */
		JSONObject submitOrder = new JSONObject();
		submitOrder.put("bookId", 1);
		submitOrder.put("customerName", "Harry");
		
		given().header("Authorization","Bearer" + accessToken).contentType(ContentType.JSON)
		.body(submitOrder.toString()).when().post("https://simple-books-api.glitch.me/orders").then().log().all();		
	}
	@Test(enabled = false)
	public void Get_An_Order() {
		//given().header("Authorization", "Bearer" + accessToken).when().
		//get("https://simple-books-api.glitch.me/orders").then().log().all();
	}
}
