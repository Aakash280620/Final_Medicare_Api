package partTwoProject;

import org.testng.annotations.Test;
import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Apitesting {
	
	@Test
	public void getdata() {
		Response res=RestAssured.get("http://localhost:8083/medicare3/show/all/products");
		
		System.out.println(res.getStatusCode());
		
		int act_code=res.getStatusCode();
		int exp_code=200;
		Assert.assertEquals(act_code, exp_code);
	}
	
	@Test
	public void validatedata() {
		
		Response res=RestAssured.get("http://localhost:8083/medicare3/show/category/2/products	");
		
		System.out.println(res.getStatusCode());
		
		int act_code=res.getStatusCode();
		int exp_code=200;
		Assert.assertEquals(act_code, exp_code);
		
		System.out.println("Response Body: ");
        res.prettyPrint();
        
        String responseBody = res.getBody().asString();
        Assert.assertTrue(responseBody.contains("Analgesics"));
	}

}
