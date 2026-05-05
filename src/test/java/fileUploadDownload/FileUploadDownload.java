package fileUploadDownload;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.io.File;

public class FileUploadDownload {

	// @Test
	void singleFileUpload() {

		File myFile = new File("/Users/sowmya/Downloads/test.txt");

		given().multiPart("file", myFile) // This is very important
				// .contentType("multipart/form-data") //RestAssured automatically sets this
				// when you use .multiPart() So this is optional

				.when().post("https://petstore.swagger.io/v2/pet/12345/uploadImage")

				.then().body("message", containsString("test.txt")).statusCode(200).log().all();

	}

	// @Test
	void multipleFileUpload() {

		File myFile1 = new File("/Users/sowmya/Downloads/test.txt");
		File myFile2 = new File("/Users/sowmya/Downloads/test.png");
		File myFile3 = new File("/Users/sowmya/Downloads/test2.json");
		File myFile4 = new File("/Users/sowmya/Downloads/test3.xml");

		given().multiPart("files", myFile1).multiPart("files", myFile2).multiPart("files", myFile3)
				.multiPart("files", myFile4)

				.when().post("https://httpbin.org/post")

				.then().body("headers.Content-Type", containsString("multipart/form-data")).statusCode(200).log().all();

	}

	// if we have multiple files like above we can create an array and store them
	// and them in multi file forma-data
	// BUT this works only for specific APIs
	// File filearr[] ={myFile1,myFile2,myFile3,myFile4};
	// .multiPart("files" , filearr)

	
	
	@Test
	void fileDownload()
	{
		
		
		given()
		.when()
		.get("https://httpbin.org/image/png")
		.then().statusCode(200).log().body();
		
		
		
	}
	
	
	
	
	
	
	
}
