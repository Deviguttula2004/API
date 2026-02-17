package rest_assuredtest;



	import org.testng.annotations.Test;

	import  static io.restassured.RestAssured.*;



	import static org.hamcrest.Matchers.*;



public class Pathparameter {
	@Test
	
	void test_path() {
		baseURI="https://reqres.in/api";
		given().header("x-api-key","reqres_658a3aa1c0844fd7a1bd469a09105cc0")
		.pathParam("id", 2)
	.queryParam("resource","users")
		.get("https://reqres.in/api/users/{id}").
		then().statusCode(200).
		body("data[4].first_name",equalTo("devi"))
		.body("data.first_name",hasItems("devi","kumari"));
	}
	
	}

