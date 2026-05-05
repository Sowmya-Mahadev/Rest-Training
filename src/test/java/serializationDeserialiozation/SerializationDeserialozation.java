package serializationDeserialiozation;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;





import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SerializationDeserialozation {

	
	
	//@Test
	void convertToPOJOtoJson() throws JsonProcessingException
	{
		
		
		// Creating Post request using POJO
		User userDetails = new User();
		
		userDetails.setUserId(1);
		userDetails.setTitle("Sowmya");
		userDetails.setBody("Test body");
		
		
//		
//		given()
//		.contentType("application/json") //In build  Converts POJO to JSON Object( Serialization)
//		.body(userDetails)
//		.when().post("https://jsonplaceholder.typicode.com/posts")
//		.then().statusCode(200);
//		
		
		
		
		// Convert POJO to JSON Object using ObjectMapper Class (Serialization)
		
		ObjectMapper obj = new ObjectMapper();
		
		 String jsonData = obj.writerWithDefaultPrettyPrinter().writeValueAsString(userDetails); // throws Exception "JsonProcessingException"
		
		System.out.println(jsonData);
			
		
	}
	
	

	@Test
	void convertJsonToPojo() throws JsonMappingException, JsonProcessingException 
	{
		
		String userJsonData = "{\n"
				+ "  \"userId\" : 1,\n"
				+ "  \"title\" : \"Sowmya\",\n"
				+ "  \"body\" : \"Test body\"\n"
				+ "}" ;
		
  // Convert JSON to POJO Object(User Object) using ObjectMapper Class (De-Serialization)
		ObjectMapper obj = new ObjectMapper();
		
		User userObj = obj.readValue(userJsonData, User.class);
		
		System.out.println(userObj.getUserId());
		System.out.println(userObj.getTitle());
		System.out.println(userObj.getBody());

		
	}
	
	
}
