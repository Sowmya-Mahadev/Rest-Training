package parsingXML;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class ParseXML {

	@Test
	void parseXMLResponse() {

		// Approach 1

//	 given().header("Accept", "application/xml") // -- To get XML response this header "Accept" is important
//				.when().get("https://petstore.swagger.io/v2/pet/findByStatus?status=available").then()
//				
//			.body("pets.Pet[0].id", equalTo("911783"));
//	

		// Approach 2

//		Response res = given().header("Accept", "application/xml") // -- To get XML response this header "Accept" is
//																	// important
//				.when().get("https://petstore.swagger.io/v2/pet/findByStatus?status=available");
//
//		Assert.assertEquals(res.getStatusCode(), 200);
//		Assert.assertEquals(res.getHeader("Content-Type"), "application/xml");
//		String petName = res.xmlPath().get("pets.Pet[0].name").toString();
//
//		Assert.assertEquals(petName, "TestPet_XML");

		
		// Approach 3

		Response res = given().accept(ContentType.XML) // important
				.when().get("https://petstore.swagger.io/v2/pet/findByStatus?status=available");
		
		XmlPath xmlObjects = new XmlPath(res.asString()); // Parsing XML response( traversing through xml response)
		
		// All pet names
	List<String> petNames = xmlObjects.getList("pets.Pet.name");
	
	boolean  flag= false;
	
	for( String names : petNames)
	{
		if (names.equals("doggie"))
		{
			flag=true;
			break;
		}
		}
		Assert.assertEquals(flag, true);
	

	}

}
