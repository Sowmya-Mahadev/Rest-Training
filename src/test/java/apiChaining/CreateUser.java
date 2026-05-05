package apiChaining;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.http.ContentType;
public class CreateUser {

	
	@Test
	void createUser(ITestContext context) {
		
		
		Faker faker = new Faker();
		
	JSONObject data = new JSONObject();
		
		data.put("name", faker.name().firstName());
		data.put("gender" , "Female");
		data.put("email" , faker.internet().emailAddress());
		data.put("status", "InActive");
	
	
	String bearerToken = "1f043e13ccafc7c90fe580d1d69db7aa184f39f383fce66b5360ea4e25b34d98";
	
	
	 int id = given()
	.header("Authorization" , "Bearer "+bearerToken)
	.contentType(ContentType.JSON)
	.body(data.toString())
	.when()
	.post("https://gorest.co.in/public/v2/users")
	.jsonPath().getInt("id"); // when we  want to fetch one particular value in the response , we write like this
	
    // context.setAttribute("userId", id); // testng.xml will work for this as all the classes are under 1 <test>
	 
	 context.getSuite().setAttribute("userId", id); //  testng2.xml will for Suite level so if classes are running in different tests also , it will work
	System.out.println("userId is "+id); 
	

	 
	}
	
}
