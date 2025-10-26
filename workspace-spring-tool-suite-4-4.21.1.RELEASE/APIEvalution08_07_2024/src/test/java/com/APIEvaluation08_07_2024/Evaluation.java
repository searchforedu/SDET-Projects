package com.APIEvaluation08_07_2024;
import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

	

public class Evaluation {
	
	String baseURL ="https://crypto-wallet-server.mock.beeceptor.com";

	@Test(enabled = false)
	public void Register_a_user_and_create_their_wallet() {
		JSONObject register = new JSONObject();
		register.put("username", "user123");
		register.put("password", "securepassword");
		register.put("email", "user@example.com");
		
		given().header( "Content-Type","application/json").contentType(ContentType.JSON).body(register.toString()).
		when().post(baseURL+"/api/v1/register").then().statusCode(200).log().all();
	}
	
	@Test(enabled = false)
	public void Login_the_user_and_generate_a_session_token() {
		JSONObject login = new JSONObject();
		login.put("username", "user123");
		login.put("password", "securepassword");
		given().header( "Content-Type","application/json").contentType(ContentType.JSON).body(login.toString()).
		when().post(baseURL+"/api/v1/login").then().statusCode(200).log().all();
		
	}
	@Test(enabled = false)
	public void Retrieve_the_wallet_balance() {
		given().when().get(baseURL+"/api/v1/balance").then().statusCode(200).log().all();
		
	}
	@Test(enabled = false)
	public void List_all_the_transactions_done_by_the_user() {
		given().when().get(baseURL+"/api/v1/transactions").then().statusCode(200).log().all();
	}
	@Test(enabled = false)
	public void Transfer_5_ETH_to_a_recipient() {
		JSONObject transfer = new JSONObject();
		transfer.put("recipient_address", "0x1234567890ABCDEF");
		transfer.put("amount", 5.0);
		transfer.put("currency", "ETH");
		given().header( "Content-Type","application/json").contentType(ContentType.JSON).body(transfer.toString()).
		when().post(baseURL+"/api/v1/transactions").then().statusCode(200).log().all();
		
		
	}
	@Test(enabled = false)
	public void Calculate_transaction_fees_and_return_estimated_cost() {
		JSONObject fees = new JSONObject();
		fees.put("amount", 2.5);
		fees.put("currency", "BTC");
		fees.put("recipient_address", "0x1234567890ABCDEF");
		
		given().header( "Content-Type","application/json").contentType(ContentType.JSON).body(fees.toString()).
		when().post(baseURL+"/api/v1/transaction_fee").then().statusCode(200).log().all();
		
	}
	@Test(enabled = true)
	public void Get_an_object_with_all_available_currency_exchange_rates() {
		///api/v1/exchange_rates
		given().when().get(baseURL+"/api/v1/exchange_rates").then().statusCode(200).log().all();
	}
}
