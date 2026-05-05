package pathAndQueryParamHandling;

import  static io.restassured.RestAssured.*;
import   static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;


public class CookiesTest {
	
	//@Test(priority=1)
	void cookies()
	{
		
		given()
		.when()
		.get("https://google.com")
		.then()
		.cookies("AEC" , "AaJma5vdCHfuumrds8Zk5T-LMAerpzLU7vpwu9Ib8u7fwHSRNjPAHAibjw") // COOKIE value will be dynamic hence test will fail
		.log().all();
		
	}

	
	@Test(priority=2)

	void getcookies()
	{
		
	Response response = given()
		.when()
		.get("https://google.com");
		
		// get single cookie info 
//	String cookieValue = response.getCookie("AEC");
//	System.out.println("cookieValue is  "+ cookieValue);
	
	// get All cookie info 
		Map<String, String> cookiesValue = response.getCookies();
		
		//System.out.print(cookiesValue.keySet());
		
		for(  String key:cookiesValue.keySet())
		{
	String cookie_value = response.getCookie(key);
	
	System.out.println(key +"     "+cookie_value);
		}
		
	}

	
	
	
	
	
	
	
	
	
}
