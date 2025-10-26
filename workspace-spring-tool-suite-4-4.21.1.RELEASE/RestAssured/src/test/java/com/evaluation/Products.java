package com.evaluation;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
public class Products {
	
	@Test(enabled = false)
	public void getAllproducts() {
		given().get("https://dummyjson.com/products").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void getSinleproducts() {
		given().get("https://dummyjson.com/products/1").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void SearchProduct() {
		given().get("https://dummyjson.com/products/search?q=phone").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void LimitAndSkips() {
		given().get("https://dummyjson.com/products/search?q=phone").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void FindByCategory() {
		given().get("https://dummyjson.com/products/categories").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void FindCategory() {
		given().get("https://dummyjson.com/products/category/smartphones").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void AddProduct() {
		JSONObject js = new JSONObject();
		js.put("title", "BMW Pencil");
		given().body(js.toJSONString()).header("Content-Type", "application/json").post("https://dummyjson.com/products/add").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void UpdateProducts() {
		JSONObject js1 = new JSONObject();
		js1.put("title:", "iPhone Galaxy +1");
		given().body(js1.toJSONString()).header("Content-Type", "application/json").put("https://dummyjson.com/products/1").then().statusCode(200).log().all();
	}
	@Test(enabled = true)
	public void ProductDelte() {
		given().delete("https://dummyjson.com/products/1").then().statusCode(200).log().all();

	}
}
