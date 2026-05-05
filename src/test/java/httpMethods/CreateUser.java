package httpMethods;

import org.testng.annotations.Test;

import  static io.restassured.RestAssured.*;
import   static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CreateUser {
	
	 Long petId; 

	@Test(priority=1)
	void getUser() 

	
	{
		
		given()
		.when()
		.get("https://petstore.swagger.io/v2/store/inventory")
		.then().statusCode(200)
		.log().all();
		
		
	}
	
	
	@Test(priority=2)
	void createPet()
	{
		
		

		    // Category
		    HashMap<String, Object> category = new HashMap<>();
		    category.put("id", 0);
		    category.put("name", "string");

		    // Tag
		    HashMap<String, Object> tag = new HashMap<>();
		    tag.put("id", 0);
		    tag.put("name", "string");

		    List<HashMap<String, Object>> tagsList = new ArrayList<>();
		    tagsList.add(tag);

		    // Photo URLs
		    List<String> photoUrls = new ArrayList<>();
		    photoUrls.add("string");

		    // Main Body
		    HashMap<String, Object> body = new HashMap<>();
		    body.put("id", 0);
		    body.put("category", category);
		    body.put("name", "doggie");
		    body.put("photoUrls", photoUrls);
		    body.put("tags", tagsList);
		    body.put("status", "available");

		   petId = given()
		        .baseUri("https://petstore.swagger.io")
		        .header("Content-Type", "application/json")
		        .body(body)
		    .when()
		        .post("/v2/pet").then().statusCode(200).extract().jsonPath().getLong("id") ;     
		}
	
		
	
	

@Test(priority=3 ,dependsOnMethods= {"createPet"})
void updateUser()
{

	// Category
    HashMap<String, Object> category = new HashMap<>();
    category.put("id", 0);
    category.put("name", "string");

    // Tag
    HashMap<String, Object> tag = new HashMap<>();
    tag.put("id", 0);
    tag.put("name", "string");

    List<HashMap<String, Object>> tagsList = new ArrayList<>();
    tagsList.add(tag);

    // Photo URLs
    List<String> photoUrls = new ArrayList<>();
    photoUrls.add("string");

    // Main Body
    HashMap<String, Object> body = new HashMap<>();
    body.put("id" , petId);
    body.put("category", category);
    body.put("name", "sowmyy");
    body.put("photoUrls", photoUrls);
    body.put("tags", tagsList);
    body.put("status", "unavailable");

    petId=given()
        .baseUri("https://petstore.swagger.io")
        .header("Content-Type", "application/json")
        .body(body)
    .when()
        .put("/v2/pet")
        .then().statusCode(200)
        .extract()
        .jsonPath()
        .getLong("id");
      
	
}

@Test(priority=4 ,dependsOnMethods ={"updateUser"})
void deleteUser()
{
	
	
		given()
        .baseUri("https://petstore.swagger.io")
        .pathParam("id", petId)
        .when()
        .delete("/v2/pet/{id}")
    .then()
        .statusCode(200)
        .log().all();
		
	
	
	
	
}






	
}	
	

