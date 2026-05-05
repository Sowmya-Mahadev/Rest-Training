package differentWaysToCreatePostRequestBody;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import org.json.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RequestBodyTypes {

	// Post request using HashMap
	Long petId;

	// @Test
	void postrequestusingHashMap() {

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

		petId = given().baseUri("https://petstore.swagger.io").header("Content-Type", "application/json").body(body)
				.when().post("/v2/pet").then().statusCode(200).extract().jsonPath().getLong("id");
	}

	// Post request using org.Json

//	@Test
	void postrequestusingOrgJsonLibrary() {
		//

		JSONObject category = new JSONObject();
		category.put("id", 0);
		category.put("name", "string");

		// Tag
		JSONObject tag = new JSONObject();
		tag.put("id", 0);
		tag.put("name", "string");

		JSONArray tagsArray = new JSONArray();
		tagsArray.put(tag);

		// Photo URLs
		JSONArray photoUrls = new JSONArray();
		photoUrls.put("string");

		// Main JSON Body
		JSONObject body = new JSONObject();
		body.put("id", 12345); // use dynamic if needed
		body.put("category", category);
		body.put("name", "doggie");
		body.put("photoUrls", photoUrls);
		body.put("tags", tagsArray);
		body.put("status", "available");

		given().baseUri("https://petstore.swagger.io").header("Content-Type", "application/json").body(body.toString()) // 🔥
																														// IMPORTANT
				.when().post("/v2/pet").then().statusCode(200).body("name", equalTo("doggie")).log().all();

	}

	// Post request using POJO class
	// 👉 “How do you send request using POJO?”

//“We create Java classes matching the JSON structure and pass the object directly to Rest Assured. It internally serializes it using Jackson

//	@Test
	void createPojoPet() {
		// Generate dynamic ID
		long petId = System.currentTimeMillis();

		// Category
		Category category = new Category();
		category.setId(1);
		category.setName("Dog");

		// Tag
		Tag tag = new Tag();
		tag.setId(1);
		tag.setName("Friendly");

		// Pet Object
		POJO_POSTRequest pet = new POJO_POSTRequest();
		pet.setId(petId);
		pet.setCategory(category);
		pet.setName("Doggie");
		pet.setPhotoUrls(Arrays.asList("url1"));
		pet.setTags(Arrays.asList(tag));
		pet.setStatus("available");

		given().baseUri("https://petstore.swagger.io").header("Content-Type", "application/json").body(pet) // 🔥 POJO
																											// directly
				.when().post("/v2/pet").then().statusCode(200).body("name", equalTo("Doggie"))
				.body("status", equalTo("available")).log().all();

	}

	@Test
	void postrequestusingExternalJsonFile()  {
		File jsonFile = new File("src/test/resources/createPet.json");

        given()
            .baseUri("https://petstore.swagger.io")
            .header("Content-Type", "application/json")
            .body(jsonFile)   // 🔥 directly pass file
        .when()
            .post("/v2/pet")
        .then()
            .statusCode(200)
            .body("name", equalTo("doggie"))
            .log().all();

}}
