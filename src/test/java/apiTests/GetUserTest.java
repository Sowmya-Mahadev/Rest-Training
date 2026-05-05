package apiTests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class GetUserTest {

	
	// Example API - https://reqres.in/api/users/2
	//https://api.zippopotam.us/in/560001


		
//		given()
//	    .relaxedHTTPSValidation()
//	    .header("Accept", "application/json")
//	    .header("User-Agent", "Mozilla/5.0")
//	.when()
//	    .get("https://reqres.in/api/users/2")
//	.then()
//	    .log().all();
	
			
//	
//	given()
//	.baseUri("https://reqres.in")
//	.header("Content-Type" ,"application/json")
//	.header("Accept" ,"application/json")
//	.when()
//	.get("/api/users/2")
//	.then()
//	.statusCode(200)
//	.body("data.id", equalTo(2)) // Hamcrest matchers (equalTo, hasItem, notNullValue) are commonly asked.
//	.log().all();
	
	
//		
//		given()
//        .relaxedHTTPSValidation()
//        .header("Accept", "application/json")
//        .header("User-Agent", "Mozilla/5.0")
//    .when()
//        .get("https://reqres.in/api/users/2")
//    .then()
//        .statusCode(200)
//        .body("data.id", equalTo(2))
//        .log().all();
	
	
	// ------ Basic Rest assured program ------
	
	
//	@Test
//	public void getPincodeDetails() {
//
//	    given()
//	        .header("Accept", "application/json")
//	    .when()
//	        .get("https://api.zippopotam.us/in/560001")
//	    .then()
//	        .statusCode(200)
//	        .body("country", equalTo("India")) //------ Hamcrest is used to validate the response
//	        .log().all();
//	}
	
	// ------ Path parameter usage  ------

//	@Test
//	public void getPincodeUsingPathParam()
//	{
//	
//     given()
//	.pathParam("country", "in") //  Part of the URL used to identify Specified Resource
//	.pathParam("pincode", "560001")
//	.when()
//	//.get("https://api.zippopotam.us/in/560001") // Number of pathParam() must exactly match {} placeholders in the URL
//	.get("https://api.zippopotam.us/{country}/{pincode}")
//	.then()
//	.statusCode(200)
//	.body("country", equalTo("India"))
//	.log().all();
//
//	}
	
	//  ------ How to extract the response and save ------
	
//	@Test
//	public void getPincodeUsingPathParam()
//	{
//	
//    String response = given()
//	.pathParam("country", "in") 
//	.pathParam("pincode", "560001")
//	.when()
//	.get("https://api.zippopotam.us/{country}/{pincode}")
//	.then()
//	.statusCode(200)
//	.body("country", equalTo("India"))
//	.extract().asString();
//    
//    System.out.print(response);
//
//	}
	
	//   ------ Usage of JsonPath to parse and  extract values from JSON responses ------
	
//	
//	@Test
//	public void getPincodeUsingPathParam()
//	{
//	
//    String response = given()
//	.pathParam("country", "in") 
//	.pathParam("pincode", "560001")
//	.when()
//	.get("https://api.zippopotam.us/{country}/{pincode}")
//	.then()
//	.statusCode(200)
//	//.body("country", equalTo("India"))
//	.extract().asString();
//    
//            JsonPath js = new JsonPath(response); // --import jsonPath
//    
//         String country = js.getString("country");
//         String placeNames = js.getString("places[0].'placename'"); // - write json path to extract places
//         
//     System.out.print(country + "\n"+placeNames );
//    
//    Assert.assertEquals(country, "India");  // Assertion Using Extracted Values
//
//	}
//	
//	




// ------ Query parameter usage ------


//@Test
//public void searchRepoUsingQueryParam() {
//
//    given()
//        .queryParam("q", "selenium")
//        .queryParam("sort", "stars")
//    .when()
//        .get("https://api.github.com/search/repositories")
//    .then()
//        .statusCode(200)
//        .log().all();
//}


// // ------ Passing multiple Query parameter using map  ------

@Test
public void searchQueryParam()
{
	
	
	HashMap<String , Object> params = new HashMap<>();
	params.put("q", "selenium");
	params.put("page", 2);
	params.put("limit", 5);  // GitHub uses per_page, not limit
	 
	
	given()
	.queryParams(params)    // ---- use queryParams when multiple parameters
	.when()
	.get("https://api.github.com/search/repositories")
	.then()
	.statusCode(200)
	.log().all();
	
	
	
}

}
