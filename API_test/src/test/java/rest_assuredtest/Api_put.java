package rest_assuredtest;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import  static io.restassured.RestAssured.*;



import static org.hamcrest.Matchers.*;



public class Api_put {
@Test
public void test_put() {
	JSONObject request =new JSONObject();
	request.put("name", "devi");
	request.put("job", "trainer1");
	
	given().
	header("Content-Type","application/json").
			header("x-api-key","reqres_658a3aa1c0844fd7a1bd469a09105cc0").
			body(request.toJSONString()).
			when().
			put("https://reqres.in/api/user/2").then().
			statusCode(200).log().all();
			

}
}
