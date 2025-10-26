package com.trelloboard;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class TrelloBoard {
   //'https://api.trello.com/1/boards/?name={name}&key=APIKey&token=APIToken'
	// API key - 4da20f252745f8c3ab82310920d35f57
	// api Token - ATTA3fc46c86ef0b6afe7136690cd9e247783ea118979703260f87c9481ba376a0547863F1CA
	//"id": "66829acbc7341e605640da52",
    //"name": "RevisionAPI",
	
	String token = "ATTA3fc46c86ef0b6afe7136690cd9e247783ea118979703260f87c9481ba376a0547863F1CA";
	String APIkey = "4da20f252745f8c3ab82310920d35f57";
	String BaseURL = "https://api.trello.com";
	String id = "66829acbc7341e605640da52";
	
	
	
	
	@Test(enabled = false)
	public void Create_a_Board() {
		/*given().queryParam("name", "RevisionAPI")
		.queryParam("key", APIkey).queryParam("token", token).header("Content-Type","application/json")
		.when().post("https://api.trello.com/1/boards/").then().log().all();*/
		
		given().queryParam("name", "RevisionAPI")
	      .queryParam("key", APIkey).queryParam("token", token).header("Content-Type","application/json")
		.when().post("https://api.trello.com/1/boards/")
		.then().assertThat().statusCode(200).contentType(ContentType.JSON).extract().asString();
		
		
	}
	@Test(enabled = false)
	public void Get_Board() {
	//https://api.trello.com/1/boards/{id}/lists?key=APIKey&token=APIToken' \
		/*"id": "66829acbc7341e605640da52",
	    "name": "RevisionAPI",
	    "desc": "",
	    "descData": null,
	    "closed": false,
	    "idOrganization": "66264892477b3d3b0542c70a",
	    "idEnterprise": null,
	    "pinned": false,
	    "url": "https://trello.com/b/egZMwyFd/revisionapi",
	    "shortUrl": "https://trello.com/b/egZMwyFd",*/
		
		given().queryParam("name", "RevisionAPI").
		queryParam("key", APIkey).queryParam("token", token).
		header("Content-Type","application/json")
		.when().get("https://api.trello.com/1/boards/"+id).then().log().all();
	}
	@Test
	public void delete_board() {
		//'https://api.trello.com/1/boards/{id}?key=APIKey&token=APIToken
		given().queryParam("name", "RevisionAPI").
		queryParam("key", APIkey).queryParam("token", token).header("Content-Type","application/json").
		when().delete("https://api.trello.com/1/boards/"+id).then().log().all();
	}
	}
	

