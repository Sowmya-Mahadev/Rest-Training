package pathAndQueryParamHandling;

import org.testng.annotations.Test;


import  static io.restassured.RestAssured.*;
import   static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class Logging {
	
	@Test
	void testLogging()
	{
		
		given()
		.when()
		.get("https://petstore.swagger.io/v2/pet/123?includeDetails=true")
		.then()
		//.log().all()  ; //it prints all the response like headers, cookies , response , status code
		// .log().body() ; //it prints only response body  
		// .log().cookies(); // it prints only cookies from the response 
		 .log().headers(); // it prints only headers from the response 

		
		
	}

}
