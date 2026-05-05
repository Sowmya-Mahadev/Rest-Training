package apiChaining;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class DeleteUser {

	@Test
	void deleteUser(ITestContext context)
	{

		String bearerToken = "1f043e13ccafc7c90fe580d1d69db7aa184f39f383fce66b5360ea4e25b34d98";
		
		
	
		// int id=(Integer) context.getAttribute("userId"); // should come from createUser class
	       int id=	(int) context.getSuite().getAttribute("userId");

		given()
		.header("Authorization" , "Bearer "+bearerToken)
		.pathParams("user_Id" , id)
		.when()
		.delete("https://gorest.co.in/public/v2/users/{user_Id}")
		.then()
		.statusCode(204)
		.log().all();
		
		
		
		
	}
	
	
	
	
}