package com.hospitalmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Doctors {
	private Connection connection;
	
	public Doctors(Connection connection) {
		this.connection=connection;
	}
	public void viewDoctors() {
		String query="Select * from doctors";
		try {
			PreparedStatement ps=connection.prepareStatement(query);
			ResultSet r=ps.executeQuery();
			System.out.println("doctor");
			System.out.println("****");
			System.out.println("|doctor id| Name   |dept|");
			while(r.next()) {
				int id=r.getInt("id");
				String name=r.getString("name");
				String dept=r.getString("dept");
				System.out.printf("| %-10s | %-7s | %-14s|\n",id,name,dept);
			}
			
			}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
		public boolean getdoctorid(int id){
			
			try {
				String query="select *from doctors where id=?";
				PreparedStatement p=connection.prepareStatement(query);
				p.setInt(1, id);
				ResultSet r=p.executeQuery();
				if(r.next()) {
					return true;
				}
				else{
					return false;
				}
			}
				catch (Exception e) {
				e.printStackTrace();
				}
			
			return false;
		}
	}


