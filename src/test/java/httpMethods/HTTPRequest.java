package httpMethods;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class HTTPRequest {

	// @Test(priority=1)
//	void getUser() {

		// Gherkin keywords

//		        given()
//
//				.when().get("https://reqres.in/api/users?page=2")
//
//				.then().statusCode(200).body("page", equalTo(2)).log().all();
//
//	}
	
	
	
	static {
        System.setProperty("https.protocols", "TLSv1.2");
        System.setProperty("java.net.useSystemProxies", "false");
        System.clearProperty("https.proxyHost");
        System.clearProperty("https.proxyPort");
        System.clearProperty("http.proxyHost");
        System.clearProperty("http.proxyPort");

        
        
        
        
    }

	@Test
	void createUser() {

		HashMap data = new HashMap();

		data.put("name", "sowmya");
		data.put("job", "QA");

//		given().
//		relaxedHTTPSValidation()
//		.contentType("application/json").body(data)
//
//				.when().post("https://reqres.in/api/users").then().statusCode(201)
//
//				.log().all();
		
        RestAssured.useRelaxedHTTPSValidation();
		
        given()
        .contentType("application/json")
        .body(data)
    .when()
        .post("https://reqres.in/api/users")
    .then()
        .statusCode(201)
        .log().all();



	}

}
