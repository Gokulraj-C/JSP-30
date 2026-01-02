package com.wipro.food.util;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBUtil {
	private static Connection con=null;
	public static Connection getDBConnection() {		
		try {
			if(con==null) {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","GOKUL","g");
		}}
		catch(Exception e) {
			System.out.print(e);
		}
		return con;
		}	
}
