package com.integrated.model;

import java.sql.*;

import com.integreated.beans.AdditionBean;

import utility.DBConnection;

public class AdditionDao {
	
	public static long nextprimarykey(){
		
		long pk = 0;
		Connection conn;
		conn = DBConnection.getConnection();
		try {
			PreparedStatement stmt = conn.prepareStatement("select Max(id_add) from addition");
			ResultSet rs = stmt.executeQuery();
			
			while(rs.next()) {
				pk = rs.getLong(1);
			}
		} 
		catch (Exception ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
			System.out.println("Error While DataBase Operations - " +ex);
		}
		return pk+1;
	}
	
	public static long insertAddDetails(AdditionBean addData) {
		int k = 0;
		// Database se Communication krne ke liye hm  
		
		try {
			Connection conn = DBConnection.getConnection();	
			PreparedStatement stmt = conn.prepareStatement("insert into addition values(?,?,?,?)");
			stmt.setLong(1, nextprimarykey());
			stmt.setLong(2, addData.getAddInput_1());
			stmt.setLong(3, addData.getAddInput_2());
			stmt.setLong(4, addData.getAddResult());
			
			k = stmt.executeUpdate();
			// k = 0;
			
		} catch (Exception ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		
		return k;
	}

}
