package com.automationPractice.utility;
import static io.restassured.RestAssured.*;

import io.restassured.response.Response;
public class RestassuredUtility {

	public String getAuthtoken(String tokenpath)
	{
		Response res= given().formParam("Client_ID", "Client")
		.formParam("Client_Seceret", "Client")
		.formParam("Grant_Type", "Client Credentials")
		.when().post("AuthURL");
		res.then().log().all();
		
		return res.jsonPath().get(tokenpath);
	}
	
	public String getJsonpath(Response res,String jsonPath)
	{
		return res.jsonPath().get(jsonPath);
	}
	
	public void getJsonXpath(Response res)
	{
		
	}
}
