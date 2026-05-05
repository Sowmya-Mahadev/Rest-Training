package parsingJson;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;

public class ParsingJsonResponseData {

	// @Test(priority=1)
	void testJsonResponse() {

//		//Approach 1
//		
//		given()
//		.contentType(ContentType.JSON)
//		.queryParam("includeDetails" , true)
//		.when()
//		.get("https://petstore.swagger.io/v2/pet/123")
//		.then()
//		.statusCode(200)
//	    .header("content-type", "application/json")
//	    .body("status", equalTo("available"));

		// Approach 2

		Response res = given().contentType(ContentType.JSON).when()
				.get("https://petstore.swagger.io/v2/pet/123?includeDetails=true");
		Assert.assertEquals(res.getStatusCode(), 200); // validation 1
		Assert.assertEquals(res.header("Content-Type"), "application/json");
		String statusValue = res.jsonPath().get("status").toString(); // useful for complex response body validation
		Assert.assertEquals(statusValue, "available");

	}

	@Test(priority = 2)
	void testJsonBodyData() {

		Response res = given().contentType(ContentType.JSON).when()
				.get("https://bookstore.toolsqa.com/BookStore/v1/Books");

		// JSONObject class --> json and json path dependency are required in pom.xml

		/*
		 * | Method | Output | | ---------------- |
		 * ---------------------------------------- | | `res.toString()` | Object
		 * reference (useless for parsing ❌) | | `res.asString()` | Actual JSON response
		 * body ✅ |
		 */

		JSONObject js = new JSONObject(res.asString()); // we cannot pass res directly bcz the type is Response type so
														// we need to convert into string i.2 jsonObject then pass

//	
//		for(int i=0 ; i<  js.getJSONArray("books").length() ; i++)
//		{
//			
//			String bookTitle = js.getJSONArray("books").getJSONObject(i).get("title").toString();
//			System.out.println(bookTitle);
//		}

		// search for title of the book
		boolean flag = false;

		for (int i = 0; i < js.getJSONArray("books").length(); i++) {

			String bookTitle = js.getJSONArray("books").getJSONObject(i).get("title").toString();

			if (bookTitle.equals("You Don't Know JS")) {
				flag = true;
				break;
			}
		}
		Assert.assertEquals(flag, true);

	}

}
