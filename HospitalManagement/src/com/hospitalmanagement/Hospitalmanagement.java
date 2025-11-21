package com.hospitalmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import javax.print.Doc;

//import jdk.internal.classfile.CodeBuilder.CatchBuilder;

public class Hospitalmanagement {
	
	private static final String url="jdbc:mysql://localhost:3306/hostipalm";
	private static final String username="root";
	private static final String password="****";
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch (Exception e) {
			
		}
		Scanner scanner = new Scanner(System.in);
		try {
			Connection connection=DriverManager.getConnection(url,username,password);
			System.out.println("connected DB");
			Patient patient = new Patient(connection, scanner);
			Doctors doctor=new Doctors(connection);
			while(true) {
				System.out.println("😅😊 Welcome to Abc Hospital management");
				System.out.println("1.Add patient");
				System.out.println("2.view patient");
				System.out.println("3.view Doctor");
				System.out.println("4.book Appointment");
				System.out.println("5.exit");
				
				System.out.println("Enter your choice");
				int choice=scanner.nextInt();
				
				switch (choice) {
				case 1:patient.addPatient();
				break;
				case 2:patient.viewPatient();
				break;
				case 3:doctor.viewDoctors();
				break;
				case 4:bookappointment(patient, doctor, connection, scanner);;
			
				System.out.println();
				break;
				
				case 5:return;
				
				default:System.out.println("Invalid request");
				
				
			}
		}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void bookappointment(Patient patient, Doctors doctors, Connection connection, Scanner scanner) {
	    System.out.println("Enter the patient id :");
	    int patientId = scanner.nextInt();
	    scanner.nextLine();

	    System.out.println("Enter the patient Name :");
	    String patientName = scanner.next();

	    System.out.println("Enter the Doctor id :");
	    int doctorid = scanner.nextInt();
	    scanner.nextLine();

	    System.out.println("Enter the Appointment date (YYYY-MM-DD) :");
	    String appointmentdate = scanner.next();

	    if (patient.getPatientId(patientId) && doctors.getdoctorid(doctorid)) {
	        if (checkdoctoravailability(doctorid, appointmentdate, connection)) {

	            String appointmentquery = "INSERT INTO appointments(patient_id, patientname, doctor_id, appointment_date) VALUES (?, ?, ?, ?)";

	            try {
	                PreparedStatement p = connection.prepareStatement(appointmentquery);
	                p.setInt(1, patientId);
	                p.setString(2, patientName);
	                p.setInt(3, doctorid);
	                p.setString(4, appointmentdate);

	                int rowsaffected = p.executeUpdate();
	                if (rowsaffected > 0) {
	                    System.out.println("✅ Appointment booked successfully!");
	                } else {
	                    System.out.println("❌ Failed to book appointment.");
	                }
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        } else {
	            System.out.println("❌ Doctor is not available on this date.");
	        }
	    } else {
	        System.out.println("❌ Invalid Patient ID or Doctor ID.");
	    }
	}

	public static boolean checkdoctoravailability(int doctorid, String appointmentdate, Connection connection) {
	    try {
	        String query = "SELECT COUNT(*) FROM appointments WHERE doctor_id=? AND appointment_date=?";
	        PreparedStatement p = connection.prepareStatement(query);
	        p.setInt(1, doctorid);
	        p.setString(2, appointmentdate);
	        ResultSet r = p.executeQuery();

	        if (r.next()) {
	            int count = r.getInt(1);
	            return count == 0; // true if no booking yet
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}


	

}
