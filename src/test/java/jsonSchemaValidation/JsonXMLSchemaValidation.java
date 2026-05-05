package jsonSchemaValidation;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;





public class JsonXMLSchemaValidation {
	
	//@Test
	void jsonSchemaValidation()
	{
		
		
	given()
	.when()
	.get("https://gorest.co.in/public/v2/users")
	.then()
	.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userDetailsJsonSchema.json"));
		
		
	}
	
	
	
	
	@Test
	void xmlSchemaValidation()
	{
		
		
	given()
	.accept(ContentType.XML)
	.when()
	.get("https://petstore.swagger.io/v2/pet/findByStatus?status=available")
	.then().statusCode(200)
	.assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("petDetailsXMLSchema.xsd"));
		
		
	}
}
