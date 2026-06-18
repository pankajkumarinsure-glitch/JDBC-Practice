package com.jdbc.userDAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.userModel.UserModel;

public class UserDao {
	
	static Connection connection;
	
	static {
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/maldah", "root", "ROOT");
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
	
	public void saveUser(UserModel m) {
		try (Statement Statement = connection.createStatement()){
			
			Statement.executeUpdate("insert into employee values("+m.getId()+", '"+m.getName()+"', '"+m.getGender()+"', "+m.getSalary()+")");
			System.out.println("UserDao.saveUser()");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	

}
