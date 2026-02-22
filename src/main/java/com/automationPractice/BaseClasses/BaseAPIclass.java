package com.automationPractice.BaseClasses;

import org.hamcrest.Matchers;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.sql.SQLException;

import com.automationPractice.utility.DBUtility;
import com.automationPractice.utility.ExcelUtility;
import com.automationPractice.utility.FileUtility;
import com.automationPractice.utility.JavaUtility;
import com.automationPractice.utility.RestassuredUtility;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseAPIclass {

	public JavaUtility jLib=new JavaUtility();
	public ExcelUtility exLib= new ExcelUtility();
	public DBUtility dbLib= new DBUtility();
	public FileUtility fLib= new FileUtility();
	public RestassuredUtility rLib= new RestassuredUtility();

	public static RequestSpecification reqspec;
	public static ResponseSpecification resspec;
	
	@BeforeSuite
	public void configBS() throws IOException, SQLException
	{
		dbLib.createReagisterDB();
		System.out.println("---DB-Connected---");
		RequestSpecBuilder req= new RequestSpecBuilder();
		req.setBaseUri(fLib.getDatafromProperty("baseurlBE"));
		req.setContentType(ContentType.JSON);
		reqspec =req.build();
		
		ResponseSpecBuilder res= new ResponseSpecBuilder();
		//res.expectContentType(ContentType.JSON);
		res.expectResponseTime(Matchers.lessThan(5000L));
		resspec=res.build();
	}
	
	@AfterSuite
	public void configAS() throws SQLException
	{
		dbLib.disconnectDB();
		System.out.println("---DB-Disconnected---");
	}
	
}
