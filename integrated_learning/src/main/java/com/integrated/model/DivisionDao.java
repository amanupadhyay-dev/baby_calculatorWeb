package com.integrated.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.integreated.beans.DivisionBean;

import utility.DBConnection;

public class DivisionDao {

public static long nextprimarykey(){
		
		long pk = 0;
		Connection conn;
		conn = DBConnection.getConnection();
		try {
			PreparedStatement stmt = conn.prepareStatement("select Max(id_div) from division_data");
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
	
	public static long insertDivDetails(DivisionBean divData) {
		long k = 0;
		// Database se Communication krne ke liye hm  
		
		try {
			Connection conn = DBConnection.getConnection();	
			PreparedStatement stmt = conn.prepareStatement("insert into division_data values(?,?,?,?)");
			stmt.setLong(1, nextprimarykey());
			stmt.setLong(2, divData.getDivInput_1());
			stmt.setLong(3, divData.getDivInput_2());
			stmt.setLong(4, divData.getDivResult());
			
			k = stmt.executeUpdate();
			// k = 0;
			
		} catch (Exception ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		
		return k;
	}

	
}
