package com.JSONPlaceholder;

import static io.restassured.RestAssured.given;

import javax.annotation.meta.When;

import org.testng.annotations.Test;

public class JSONPlaceholder {
             //String BaseUrl="https://app.beeceptor.com/mock-server/json-placeholder";
	@Test
	public void List_all_available_blog_posts() {
		//given().header("Content-Type","application/json").when().get
		//("https://app.beeceptor.com/mock-server/json-placeholder/posts").then().statusCode(200).log().all();
		given().get("https://json-placeholder.mock.beeceptor.com/posts").then().statusCode(200).log().all();
	}
	@Test
	public void Retrieve_a_post_by_passing_an_integer_ID() {
		given().get("https://json-placeholder.mock.beeceptor.com/posts").then().statusCode(200).log().all();
	}
	@Test
	public void Listing_all_the_blog_comments() {
		
	}
	@Test
	public void Retrieve_a_comment_by_passing_and_numeric() {
		
	}
	@Test
	public void Login_example_with_failed_attempt() {
		
	}
	@Test
	public void Login_the_user_successfully_and_generate_a_JWT_token() {
		
	}
	@Test
	public void Default_response_Returns_metadata_about_this_API() {
		
	}
}
