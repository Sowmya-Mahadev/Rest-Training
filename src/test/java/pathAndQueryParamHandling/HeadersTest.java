package pathAndQueryParamHandling;


import  static io.restassured.RestAssured.*;
import   static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class HeadersTest {
	
	//@Test(priority=1)
		void hedaers()
		{
			
			given()
			.when()
			.get("https://google.com")
			.then()
			.header("Content-Type", "text/html; charset=ISO-8859-1")
			.and()// optional method;
			.header("Content-Encoding", "gzip")
			.header("Server", "gws");
		   
			
		}
		
		
		@Test(priority=2)
		void getHeaders()
		{
			
			Response response = given()
			.when()
			.get("https://google.com");
			
		// get single header info
//		String headerValue = response.getHeader("Content-Type");
//		System.out.print("Value of contentType header "+headerValue);
			
		
		//get all headers info
		
		Headers headerValues = response.getHeaders();
		
		for(  Header headerValue: headerValues  )
		{
			
			System.out.println(headerValue.getName()+" : "+headerValue.getValue());
			
		}
		
		
		}


}
