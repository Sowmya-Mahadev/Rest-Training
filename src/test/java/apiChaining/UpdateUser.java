package apiChaining;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import com.github.javafaker.Faker;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateUser {

	@Test
	void updateUser(ITestContext context)
	{
		

		Faker faker = new Faker();
		
	JSONObject data = new JSONObject();
		
		data.put("name", faker.name().firstName());
		data.put("gender" , "Male");
		data.put("email" , faker.internet().emailAddress());
		data.put("status", "Active");
	
	
	String bearerToken = "1f043e13ccafc7c90fe580d1d69db7aa184f39f383fce66b5360ea4e25b34d98";
	
	//int id= (Integer) context.getAttribute("userId");
    int id=	(int) context.getSuite().getAttribute("userId");

	
	given()
	.header("Authorization" , "Bearer "+bearerToken)
	.contentType(ContentType.JSON)
	.pathParam("user_Id", id)
	.body(data.toString())
	.when()
	.put("https://gorest.co.in/public/v2/users/{user_Id}")
	.then().statusCode(200).log().all();	
	
		
		
	}
	
	
	
}
