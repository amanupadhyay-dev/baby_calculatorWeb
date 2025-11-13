package com.integrated.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


import com.integreated.beans.ContactBean;


import utility.DBConnection;

public class ContactDao {

public static long nextprimarykey(){
		
		long pk = 0;
		Connection conn;
		conn = DBConnection.getConnection();
		try {
			PreparedStatement stmt = conn.prepareStatement("select Max(id_contact) from contact_query");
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
	
	public static long insertIntoContact(ContactBean contactData) {
		long k = 0;
		// Database se Communication krne ke liye hm  
		
		try {
			Connection conn = DBConnection.getConnection();	
			PreparedStatement stmt = conn.prepareStatement("INSERT INTO contact_query values(?,?,?,?,?,?)");
			stmt.setLong(1, nextprimarykey());
			stmt.setString(2, contactData.getUserName());
			stmt.setString(3,  contactData.getUserEmail());
			stmt.setString(4,  contactData.getUserMobileNo());
			stmt.setString(5,  contactData.getQuerySubject());
			stmt.setString(6,  contactData.getQueryDescription());
			
			k = stmt.executeUpdate();
			// k = 0;
			
		} catch (Exception ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		
		return k;
	}

	
	
}
