package com.codegnan.javaapp05032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.codegnan.javaapp05032026.entity.Employee;

public class MainProgram {
	public static void main(String[] args) {
		Connection dbConn = null;
		Statement dbStmt = null;
		ResultSet dbResultSet = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", "root" ,"Dad143@sis");
			dbStmt = dbConn.createStatement();
			
			String sql = "SELECT * FROM employee_information ";
			
			
			 dbResultSet =	dbStmt.executeQuery(sql);
			 ArrayList<Employee>employeeList = new ArrayList<Employee>();
			
			while(dbResultSet.next()) {
				Employee employee =new Employee();
				employee.setEmployeeId(dbResultSet.getInt("employee_id"));
				employee.setFirstName(dbResultSet.getString("first_name"));
				employee.setLastName(dbResultSet.getString("last_name"));
				employee.setDateOfJoining(dbResultSet.getString("date_of_joining"));
				employee.setEmailAddress(dbResultSet.getString("email_address"));
				employee.setMobileNumber(dbResultSet.getString("mobile_number"));
				
				employeeList.add(employee);
			}
			for(Employee employee: employeeList) {
				System.out.println(employee);
			}
				
			
				
				
				
				/*String employee[] =  {
				
				dbResultSet.getString("employee_id"),
				dbResultSet.getString("first_name"),
				dbResultSet.getString("last_name"),
				dbResultSet.getString("date_of_joining"),
				dbResultSet.getString("email_address"),
				dbResultSet.getString("mobile_number"),
				};
				
				for(String data : employee) {
					System.out.println(data);
				}*/
				
			
			
			
		} catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (dbResultSet != null) {
					dbResultSet.close();					
				}
				if (dbStmt != null) {
					dbStmt.close();					
				}
				
				if (dbConn != null) {
					dbConn.close();
				}
			} catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
	}
}