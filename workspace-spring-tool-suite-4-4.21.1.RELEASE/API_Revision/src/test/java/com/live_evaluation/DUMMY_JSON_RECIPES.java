package com.live_evaluation;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;
public class DUMMY_JSON_RECIPES {                           // Live evaluation by Vandna mam
            
	String baseUrl = "https://dummyjson.com/";
	
	@Test(enabled = false)
	public void Get_all_recipes() {
		given().when().get("https://dummyjson.com/recipes").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void Get_a_single_recipes() {
		given().when().get(baseUrl+"recipes/1").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void Search_recipes() {
		//recipes/search?q=Margherita
		//given().when().get("https://dummyjson.com/recipes/search?q=Margherita")
		//.then().statusCode(200).log().all();
		given().when().get(baseUrl+"recipes/search?q=Margherita")
		.then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void Limit_Skip_recipes(){
		//'https://dummyjson.com/recipes?limit=10&skip=10&select=name,image'
		//given().header("Content-Type","application/json").when().
		//get(baseUrl+"recipes?limit=10&skip=10&select=name,image").
		//then().statusCode(200).log().all();
		given().queryParam("limit", 10).queryParam("skip", 10).queryParam("select", "name,image").
		header("Content-Type","application/json").when().get("https://dummyjson.com/recipes").
		then().statusCode(200).log().all();
	      
	}
	@Test(enabled = false)
	public void Sort_Recipes() {
		//https://dummyjson.com/recipes?sortBy=name&order=asc
		given().queryParam("sortBy", "name").queryParam("order", "asc").
		when().get(baseUrl+"recipes").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public  void Get_all_recipes_by_tag() {
		//'https://dummyjson.com/recipes/tags'
		given().when().get(baseUrl+"recipes/tags").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void Get_recipes_by_tag() {
		//'https://dummyjson.com/recipes/tag/Pakistani'
		given().when().get(baseUrl+"recipes/tag/Pakistani").then().statusCode(200).log().all();
	}
	@Test
	public void Get_all_recipes_by_meal() {
		//'https://dummyjson.com/recipes/meal-type/snack'
		given().when().get(baseUrl+"recipes/meal-type/snack").then().statusCode(200).log().all();
	}
}
