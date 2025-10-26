package com.dummyAPIEmployee;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
public class Employee {

	@Test(enabled =false)
	public void getEmployee() {
		given().get("https://dummy.restapiexample.com/api/v1/employees")
		.then().statusCode(200).log().all();
	}
	
	@Test(enabled =false)
	public void getEmployeeByID() {
		given().get("https://dummy.restapiexample.com/api/v1/employee/1")
		.then().statusCode(200).log().all();
	}
	
	@Test(enabled = false)
	public void createEmployee() {
		JSONObject jsobj = new JSONObject();
		jsobj.put("name", "test");
		jsobj.put("salary", "123");
		jsobj.put("age", "23"); 
		given().body(jsobj.toJSONString()).when().post("https://dummy.restapiexample.com/api/v1/create")
		.then().statusCode(200).log().all();
		
	}
	@Test(enabled = false)
	public void UpdateEmployee() {
		JSONObject jsobj1 = new JSONObject();
		jsobj1.put("name", "test");
		jsobj1.put("salary", "123");
		jsobj1.put("age", "23"); 
		given().body(jsobj1.toJSONString()).when().put("https://dummy.restapiexample.com/api/v1/update/21")
		.then().statusCode(200).log().all();
	}
	
	@Test(enabled = true)
	public void deleteEmployee() {
		given().delete("https://dummy.restapiexample.com/api/v1/delete/2")
		.then().statusCode(200).log().all();
	}
}
