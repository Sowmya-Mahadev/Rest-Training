package authentication;

import org.testng.annotations.Test;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class Authorization {

	
	// Basic AUth
   // @Test(priority=1)
	void basicAuth()
	{
		
		given()
		.auth().basic("postman", "password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200)
		.body("authenticated", equalTo(true)).log().all();
		
	}
	
	
	
	// Digest AUth

	//@Test(priority=2)
	void digestAuth()
	{
		
		given().auth().digest("postman", "password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200)
		.body("authenticated", equalTo(true)).log().all();
		
}
	
	
	// Preemptive AUth
	
	//@Test(priority=3)
	void preEmptiveAuth()
	{
		
		given().auth().preemptive().basic("postman", "password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200)
		.body("authenticated", equalTo(true)).log().all();
		
} 
	// Bearer Token
	//@Test
	void bearerTokenAuth()
	{
		
		String Token= "test123";
		
		given().header("Authorization" , "Bearer "+Token)
		.when()
		.get("https://httpbin.org/bearer")
		.then()
	    .log().all();
		
		
	}
	
	
	// oAuth 1.0 authentication
	
	//@Test
	void oAuth1Token()
	{
		
		given().auth().oauth("consumerKey", "consumerSecret", "accessToken", "tokenSecret")
		.when()
		.get("https://httpbin.org/bearer")
		.then()
	    .log().all();
		
		
	}
	
	
	// oAuth 2.0 authentication
	
		@Test
		void oAuth2Token()
		{
			
			given().auth().oauth2("Bearer dummy_access_token_123")
			.when()
			.get("https://example.com/api/users")
			.then()
		    .log().all();
			
			
		}
		
	
	
		// API key authentication
		
			@Test
			void apiKeyToken()
			{
				//Approach 1
				
				given().queryParams("api_key", "demo12345")
				.when()
				.get("https://example.com/api/users")
				.then().statusCode(200)
			    .log().all();
				
				
			}
			
	
	
	
}