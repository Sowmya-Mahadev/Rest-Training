package pathAndQueryParamHandling;

import  static io.restassured.RestAssured.*;
import   static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;



public class PathAndQueryParameters {
	
	@Test
	
	void pathAndqueyParametrs()
	{
		
		given()
		.pathParam("petId" , 123) // pathParameter is just like variable we have to define in the request , if we have multiple path parameter we have to mention multiple times  
		.queryParam("includeDetails" , true) //queryParameter  we should not define in the request , if we have multiple query parameter we have to mention multiple times  
		.when()
		.get("https://petstore.swagger.io/v2/pet/{petId}")
		.then()
		.statusCode(200)
		.log().all();
		
		
		
	}

}
