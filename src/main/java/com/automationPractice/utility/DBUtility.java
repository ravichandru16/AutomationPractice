package com.automationPractice.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.protocol.Resultset;
import com.mysql.jdbc.Driver;

public class DBUtility {

	Connection conn;
	Resultset res;
	//create and Register DB
	public void  createReagisterDB() throws SQLException
	{
		Driver driver= new Driver();
		DriverManager.registerDriver(driver);
		conn= DriverManager.getConnection(IpathConstant.DBurl,IpathConstant.DBusername,IpathConstant.DBpassword);
	}
	
	//createStatment
	public ResultSet createStatment(String query) throws SQLException
	{
		Statement stmt=conn.createStatement();
		return stmt.executeQuery(query);
	}
	
	//Update Query
	public int executeQuery(String update) throws SQLException
	{
		Statement stmt=conn.createStatement();
		return stmt.executeUpdate(update);
	}
	
	//Disconnect DB
	public void disconnectDB() throws SQLException
	{
		conn.close();
	}
	
}
