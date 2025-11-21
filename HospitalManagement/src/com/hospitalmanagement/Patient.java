package com.hospitalmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Patient {
	private Connection connection;
	private Scanner scan;

	public Patient(Connection connection,Scanner scan) {
		this.connection=connection;
		this.scan=scan;
	}
	public void addPatient() {
		scan.nextLine();
		System.out.println("Enter the patient name: ");
		String name=scan.nextLine();
		System.out.println("Enter the age of patient: ");
		int age=scan.nextInt();
		scan.nextLine();
		System.out.println("Enter the gender of patients: ");
		String gender=scan.nextLine();
		try {
			String query="insert into patients(name,age,gender) values (?,?,?)";
			PreparedStatement ps=connection.prepareStatement(query);
			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setString(3, gender);
			int affectedrows=ps.executeUpdate();
			if(affectedrows>0) {
				System.out.println("Patient added");
			}
			else {
				System.out.println("Failed");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}
	public void viewPatient() {
		String query="Select *from patients";
		try {
			PreparedStatement ps=connection.prepareStatement(query);
			ResultSet r =ps.executeQuery();
			System.out.println("Patients");
			System.out.println("__________**********_______________");
			System.out.println("patients id| name | age | gender | ");
			while(r.next()) {
				int id=r.getInt("id");
				String name=r.getString("name");
				int age=r.getInt("age");
				String gender=r.getString("gender");
				System.out.printf("|%-12s|%-8s|%-8s|%-10s|\n",id,name,age,gender);

			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}


	}
	public boolean getPatientId(int id) {
		String query="Select *from patients where id=?";
		try {
			PreparedStatement ps=connection.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet r=ps.executeQuery();
			if(r.next()) {
				return true;
			}
			else {
				return false;
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return false;

	}

}
