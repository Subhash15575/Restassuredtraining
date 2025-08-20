package day1;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;



/* given()
 * pre-requisite
 * 
 * when()
 * get,post,put,delete
 * 
 * then()
 * validation,status code
 * 
 * 
 * 
 * 
 */

public class HttpRequest {
	int id;
	@Test(priority=1)
	void getUser()
	{
		given()
		
		.when()
		.get("https://reqres.in/api/users?page=2")
		
		.then()
		.statusCode(200)
		.body("page",equalTo(2))
		.log().all();
		
	}
	@Test(priority=2)
	void createUser()
	{
		
		HashMap data=new HashMap();
		data.put("name","Subhash");
		data.put("job","QAEngineer");
		
		id=given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.post("https://reqres.in/api/users")
		.jsonPath().getInt("id");
		
		//.then()
		
		
		
	}
	@Test(priority=3,dependsOnMethods= {"createUser"})
	void updateUser()
	{
		HashMap data=new HashMap();
		data.put("name", "Karishma");
		data.put("job", "cook");
		
		given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.put("https://reqres.in/api/users/"+id)
		
		.then()
		.statusCode(200)
		.log().all();
	}

}
