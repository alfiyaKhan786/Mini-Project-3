package com.student;
import java.sql.*;
public class DBConnection {
public static Connection getConnection() throws Exception{
	Class.forName("com.mysql.cj.jdbc.Driver");
	return DriverManager.getConnection(
			"jdbc:mysql://localhost:3306/DB",
			"root",
			"arhamKhan1786@0");
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
