package com.curd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class CurdOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Emp curd=new Emp();
		Scanner sc=new Scanner(System.in);
		int choice;
		do {
            System.out.println("\n===== EMPLOYEE CRUD MENU =====");
            System.out.println("1. Create Table");
            System.out.println("2. Insert Data");
            System.out.println("3. Read Data");
            System.out.println("4. Update Data");
            System.out.println("5. Delete Data");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
		switch (choice) {
	        case 1:
	            curd.createTable();
	            break;
	
	        case 2:
	            System.out.print("Enter ID: ");
	            int id = sc.nextInt();
	            sc.nextLine();
	            System.out.print("Enter Name: ");
	            String name = sc.nextLine();
	            System.out.print("Enter Location: ");
	            String loc = sc.nextLine();
	            System.out.print("Enter Dept: ");
	            String dept = sc.nextLine();
	            System.out.print("Enter Salary: ");
	            int sal = sc.nextInt();
	            curd.insertTable(id, name, loc, dept, sal);
	            break;
	
	        case 3:
	            curd.readData();
	            break;
	
	        case 4:
	            System.out.print("Enter ID to Update: ");
	            int uid = sc.nextInt();
	            sc.nextLine();
	            System.out.print("Enter New Name: ");
	            String newName = sc.nextLine();
	            System.out.print("Enter New Location: ");
	            String newLoc = sc.nextLine();
	            System.out.print("Enter New Dept: ");
	            String newDept = sc.nextLine();
	            System.out.print("Enter New Salary: ");
	            int newSal = sc.nextInt();
	            curd.updateData(uid, newName, newLoc, newDept, newSal);
	            break;
	
	        case 5:
	            System.out.print("Enter ID to Delete: ");
	            int did = sc.nextInt();
	            curd.deleteData(did);
	            break;
		
	        default:
	            System.out.println("Invalid Choice");
	    }
	} while (choice != 5);
	
	sc.close();
	}
}
class Emp{
	String url="jdbc:mysql://localhost:3306/DBJEEAUG";
	String user="root";
	String pass="Jyothi@720";
	public void createTable() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.
			getConnection(url,user,pass);
			Statement st=con.createStatement();
			st.executeUpdate("CREATE TABLE EMP"
					+ "(ID INT,"
					+ "NAME VARCHAR(40),"
					+ "LOCATION VARCHAR(40),"
					+ "DEPT VARCHAR(40),"
					+ "SALARY INT)");
			System.out.println("Table creation is successfull");
			st.close();
			con.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void insertTable(int ID,String NAME,String LOCATION,String DEPT,int SALARY) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.
			getConnection(url,user,pass);
			PreparedStatement pst=con.prepareStatement("INSERT INTO EMP VALUES(?,?,?,?,?)");
			pst.setInt(1, ID);
            pst.setString(2, NAME);
            pst.setString(3, LOCATION);
            pst.setString(4, DEPT);
            pst.setInt(5, SALARY);
			pst.executeUpdate();
			pst.close();
			con.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void readData() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.
			getConnection(url,user,pass);
			PreparedStatement pst=con.prepareStatement("SELECT * FROM EMP");
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt("ID"));
				System.out.println(rs.getString("NAME"));
				System.out.println(rs.getString("LOCATION"));
				System.out.println(rs.getString("DEPT"));
				System.out.println(rs.getInt("SALARY"));
			}
			rs.close();
			pst.close();
			con.close();
		}catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
		}
	}
	public void updateData(int ID,String NAME, String LOCATION, String DEPT, int SALARY) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.
			getConnection(url,user,pass);
			PreparedStatement pst=con.prepareStatement("UPDATE EMP SET NAME=?, LOCATION=?, DEPT=?, SALARY=? WHERE ID=?");
			pst.setString(1, NAME);
            pst.setString(2, LOCATION);
            pst.setString(3, DEPT);
            pst.setInt(4, SALARY);
            pst.setInt(5, ID);
            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Record updated!");
            } else {
                System.out.println("No record found with ID: " + ID);
            }
			pst.close();
			con.close();
		}catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void deleteData(int ID) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,user,pass);
			PreparedStatement pst=con.prepareStatement("DELETE FROM EMP WHERE ID=?");
			pst.setInt(1, ID);
			int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Record deleted!");
            } else {
                System.out.println("No record found with ID: " + ID);
            }
		}catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
