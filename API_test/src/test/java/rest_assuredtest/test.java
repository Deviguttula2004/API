package rest_assuredtest;



import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;

public class test {


	@Test(enabled=true)
	void test_get() {
		baseURI ="https://reqres.in/api";
		
		given().header("x-api-key","reqres_658a3aa1c0844fd7a1bd469a09105cc0").
		get("/user?page=2").then().statusCode(200).log().all();
	}
	@Test(enabled=false)
	void test_get1() {
		RequestSpecification httpRequest= RestAssured.given();
		httpRequest.header("x-api-key","reqres_658a3aa1c0844fd7a1bd469a09105cc0");
		httpRequest.baseUri("https://reqres.in/api");	
		Response response =httpRequest.get("/users?page=2");
		
		System.out.println(response.getBody().asString());
		System.out.println(response.getStatusCode());
		
		System.out.println(response.getStatusLine());
		System.out.println(response.getHeader("content-type"));
		int code =response.getStatusCode();
		Assert.assertEquals(code,201);
	}
	@Test
	void test_get2() {
		baseURI="https://reqres.in/api";
		given().header("x-api-key","reqres_658a3aa1c0844fd7a1bd469a09105cc0")
		.get("/users?page=2").
		then().statusCode(200).
		body("data[4].first_name",equalTo("devi"))
		.body("data.first_name",hasItems("devi","kumari"));
	}
	
	}
	


