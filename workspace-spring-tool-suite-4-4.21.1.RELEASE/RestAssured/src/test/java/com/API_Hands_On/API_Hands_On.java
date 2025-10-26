package com.API_Hands_On;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class API_Hands_On {
                 // Token Rest_Assured - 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
	
	   String accessToken ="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"; 

	
	    @Test(enabled = false) //1
		public void CREATE_A_REPOSITORY_FOR_A_AUTHENTICATED_USER() {
	    	
	    	JSONObject js = new JSONObject();
	    	js.put("name", "Hello-World");
	    	js.put("description", "This is your first repo!");
	    	js.put("homepage", "https://github.com");
	    	js.put("private", "false");
	    	js.put("is_template", "true");
	    	
	    	given().header("Authorization","Bearer " + accessToken).contentType(ContentType.JSON).
	    	body(js.toJSONString()).when().post("https://api.github.com/user/repos").then().log().all();
	    	
			
		}
	    @Test(enabled = false) 	//2
	    public void UPDATE_A_REPOSITORY() {
		    //https://api.github.com/repos/Hariom-Kumar7/Hello-Dark-World
	    	JSONObject jsUpdate = new JSONObject();
	    	jsUpdate.put("name", "Harry");
	    	jsUpdate.put("description", "This is your first repository for IDE API");
	    	jsUpdate.put("homepage", "https://github.com");
	    	jsUpdate.put("private", "true");
	    	jsUpdate.put("has_issues", "true");
	    	jsUpdate.put("has_projects", "true");
	    	jsUpdate.put("has_wiki", "true");
	    	
	    	given().header("Authorization","Bearer " + accessToken).contentType(ContentType.JSON).
	    	body(jsUpdate.toJSONString()).when().patch("https://api.github.com/repos/Hariom-Kumar7/Hello-World").then().log().all();
	    	
	    }
	    
	    @Test(enabled = false)	//3
	    public void DELETE_A_REPOSITORY() {
	    //Hariom-Kumar7/API-Hands-On
	    //"html_url": "https://github.com/Hariom-Kumar7/Harry"
	    //https://api.github.com/repos/OWNER/REPO
	    	
	    	given().header("Authorization","Bearer " + accessToken).when().delete("https://api.github.com/repos/Hariom-Kumar7/API-Hands-On").then().log().all();
	    }
	    
	    @Test(enabled = false)	//4
	    public void GET_A_REPOSITORY() {
	    	//  https://api.github.com/repos/OWNER/REPO
	    	given().header("Authorization","Bearer " + accessToken).when().get("https://api.github.com/repos/Hariom-Kumar7/Harry").then().log().all();
	    }
	    @Test(enabled = false)	//7
	    public void LIST_REPOSITORIES_FOR_A_USER() {
	    	//https://api.github.com/users/USERNAME/repos
	    	given().header("Authorization","Bearer " + accessToken).when().get("https://api.github.com/users/Hariom-Kumar7/repos").then().log().all();
	    }
	    @Test(enabled = false)	//8
	    public void  LIST_REPOSITORY_LANGUAGE() {
	    	//https://api.github.com/repos/OWNER/REPO/languages
	    	given().header("Authorization","Bearer " + accessToken).when().get("https://api.github.com/repos/Hariom-Kumar7/Harry/languages").then().log().all();
	    }
	    @Test(enabled = false)	//9
	    public void LIST_PUBLIC_REPOSITORIES() {
	    	//https://api.github.com/repositories
	    	given().header("Authorization","Bearer " + accessToken).when().get("https://api.github.com/repositories").then().statusCode(200).log().all();
	    }
        @Test(enabled = false)	//10
        public void CREATE_O_UPDATE_FILE_CONTENT() {
        	//{"message":"my commit message","committer":{"name":"Monalisa Octocat","email":"octocat@github.com"},"content":"bXkgbmV3IGZpbGUgY29udGVudHM="}'
        	//https://api.github.com/repos/OWNER/REPO/contents/PATH
        	
        	JSONObject committer = new JSONObject();
        	committer.put("name", "Monalisa Octocat");
        	committer.put("email", "octocat@github.com");
        	
        	JSONObject js = new JSONObject();
        	js.put("message", "my commit message");
        	js.put("committer", committer);
        	js.put("content", "bXkgbmV3IGZpbGUgY29udGVudHM=");
        	
        	given().header("Authorization","Bearer " + accessToken).contentType(ContentType.JSON).body(js.toJSONString()).
        	put("https://api.github.com/repos/Hariom-Kumar7/Harry/contents/PATH").then().log().all();
        	
        }
        @Test(enabled = true)	//11
        public void DELETE_A_FILE() {
        	//https://api.github.com/repos/OWNER/REPO/contents/PATH \
        	//{"message":"my commit message","committer":{"name":"Monalisa Octocat","email":"octocat@github.com"},"sha":"329688480d39049927147c162b9d2deaf885005f"}'
        	//"sha": "0d5a690c8fad5e605a6e8766295d9d459d65de42",
        	JSONObject deletefile = new JSONObject();
        	deletefile.put("name", "Monalisa Octocat");
        	deletefile.put("email", "octocat@github.com");
        	
        	JSONObject js2 = new JSONObject();
        	js2.put("message", "my commit message");
        	js2.put("committer", deletefile);
        	js2.put("sha", "0d5a690c8fad5e605a6e8766295d9d459d65de42");
        	given().header("Authorization","Bearer " + accessToken).contentType(ContentType.JSON).body(js2.toJSONString()).
        	delete("https://api.github.com/repos/Hariom-Kumar7/Harry/contents/PATH").then().log().all();
        	
        }
        @Test(enabled = false)	//12
        public void LIST_REPOSITORY_TAGS() {
        	//https://api.github.com/repos/OWNER/REPO/tags
        	given().header("Authorization","Bearer " + accessToken).when().get("https://api.github.com/repos/Hariom-Kumar7/Harry/tags")
        	.then().log().all();
        }
        @Test(enabled = false)	//13
        public void CREATE_AN_AUTOLINK_REFERENCE_FOR_A_REPOSITORY() {
        	//https://api.github.com/repos/OWNER/REPO/autolinks
        	//{"key_prefix":"TICKET-","url_template":"https://example.com/TICKET?query=<num>","is_alphanumeric":true}
        	JSONObject autoLink = new JSONObject();
        	autoLink.put("key_prefix", "Token");
        	autoLink.put("url_template", "https://example.com/TICKET?query=<num>");
        	autoLink.put("is_alphanumeric",true);
        	given().header("Authorization","Bearer " + accessToken).contentType(ContentType.JSON).
        	body(autoLink.toJSONString()).post("https://api.github.com/repos/Hariom-Kumar7/Harry/autolinks").then().log().all();
        	
        }
        @Test(enabled = false)	//14
        public void GET_ALL_REPOSITORY_TOPICS() {
        	//https://api.github.com/repos/OWNER/REPO/topics
        	given().header("Authorization","Bearer " + accessToken).when().get("https://api.github.com/repos/Hariom-Kumar7/Harry/topics").then().log().all();
        }
        @Test(enabled = false)	//15
        public void GET_AN_AUTOLINK_REFERENCE_FOR_A_REPOSITORY() {
        	/*
        	  "id": 4221347,
              "key_prefix": "Token",
              "url_template": "https://example.com/TICKET?query=<num>",
              "is_alphanumeric": true
        	 */
        	//https://api.github.com/repos/OWNER/REPO/autolinks/AUTOLINK_ID
        	given().header("Authorization","Bearer " + accessToken).when().get("https://api.github.com/repos/Hariom-Kumar7/Harry/autolinks/4221347").then().log().all();
        	
        }
        @Test(enabled = false)	//16
        public void DELETE_FROM_AN_AUTOLINK_REFERENCE_FOR_A_REPOSITORY() {
        	// https://api.github.com/repos/OWNER/REPO/autolinks/AUTOLINK_ID
        	given().header("Authorization","Bearer " + accessToken).when().delete("https://api.github.com/repos/Hariom-Kumar7/Harry/autolinks/4221347").then().log().all();
        }
        @Test(enabled = false)	//17
        public void GET_AREPOSITORY() {
        	//https://api.github.com/repos/OWNER/REPO
        	given().header("Authorization","Bearer " + accessToken).when().get("https://api.github.com/repos/Hariom-Kumar7/Harry").then().log().all();
        }
        @Test(enabled = false)	//18
        public void REPLACE_ALL_REPOSITORY_TOPICS() {
        	//https://api.github.com/repos/OWNER/REPO/topics
        	//{"names":["octocat","atom","electron","api"]}'
        
        	
        	   
        		JSONObject js = new JSONObject();
        		List<String> name = List.of("octocat", "atom", "electron", "api");
        		js.put("names", name);
        		given().header("Authorization", "Bearer " + accessToken).contentType(ContentType.JSON)
        		.body(js.toJSONString()).when().put("https://api.github.com/repos/Hariom-Kumar7/Harry/topics")
        		.then().log().all();
        	
        }


}
