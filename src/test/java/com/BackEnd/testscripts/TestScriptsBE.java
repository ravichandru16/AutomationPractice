package com.BackEnd.testscripts;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import com.automationPractice.BaseClasses.BaseAPIclass;
import com.automationPractice.utility.IEndpoints;

public class TestScriptsBE extends BaseAPIclass {

	@Test
	public void getAllProducts()
	{
		given().spec(reqspec)
		.when().get(IEndpoints.getProductlist)
		.then().statusCode(200).spec(resspec).log().all();
	}
	
	@Test
	public void getProductListwithPost()
	{
		given().spec(reqspec)
		.when().post(IEndpoints.getProductlist)
		.then().statusCode(200).spec(resspec).log().all();//exp status  code:405
	}
	
	@Test
	public void getAllBrandList()
	{
		given().spec(reqspec)
		.get(IEndpoints.getBrandlist)
		.then().statusCode(200).spec(resspec).log().all();
	}
	
	@Test
	public void getAllBrandwithPut()
	{
		given().spec(reqspec)
		.when().put(IEndpoints.getBrandlist)
		.then().statusCode(405).spec(resspec).log().all();
	}
	
	@Test
	public void searchProductwithPost()
	{
		given().spec(reqspec).pathParam("search_product ", "tshirt")
		.post(IEndpoints.searchProduct)
		.then().statusCode(200).spec(resspec).log().all();
	}
	
	@Test
	public void searchProductwithoutParam()
	{
		given().spec(reqspec)
		.post(IEndpoints.searchProduct)
		.then().statusCode(400).spec(resspec).log().all();
	}
	
}
