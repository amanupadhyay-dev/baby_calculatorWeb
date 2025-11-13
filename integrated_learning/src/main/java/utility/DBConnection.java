package utility;

import java.sql.*;

public class DBConnection {

	public static Connection getConnection() {
		
		// Driver Load 1st Step 
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = 
			DriverManager.getConnection("jdbc:mysql://localhost:3306/baby_calculator", "root", "root");
		    System.out.println("DataBase Connection Sucessful " +con);
			return con;
		}
		catch (Exception ex) {
			// TODO Auto-generated catch block
			System.out.println("Error While Connecting Database "+ex);
			return null;
		}
	}
/*	
 * public static void main(String[] args) {
		System.out.println(DBConnection.getConnection());
		}
*/
	}

