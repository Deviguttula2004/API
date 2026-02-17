package rest_assuredtest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class authentication {
@Test(enabled=true)
public void one() {
	//public static void main(String[] args) {
	RestAssured.baseURI="https://api.github.com";
	RestAssured.basePath="/user/Deviguttula2004/repos";
	RequestSpecification requestspec= RestAssured.given();
	
	requestspec.header("Authorization","Bearer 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");
	Response response =requestspec.get();
	JsonPath jsonpath= response.jsonPath();
	String resposname =jsonpath.getString("name");
	System.out.println(resposname);
	Assert.assertEquals(response.statusCode(), 200);
	
}
}