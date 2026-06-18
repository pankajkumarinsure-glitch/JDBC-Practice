package com.jdbc.userDAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.userModel.UserModel;

public class UserDao2 {

	static Connection connection;

	static {
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/maldah", "root", "ROOT");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void insertUser(UserModel user) {
		try (Statement statement = connection.createStatement()) {
			statement.executeUpdate("insert into employee values ("+user.getId()+", '"+user.getName()+"', '"+user.getGender()+"', "+user.getSalary()+")");
			System.out.println("UserDao2.insertUser()");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void updateUser(UserModel user) {
		try (Statement statement = connection.createStatement()) {
			statement.executeUpdate("update employee set name = '"+user.getName()+"', salary = "+user.getSalary()+" where id = "+user.getId()+" )");
			System.out.println("UserDao2.updateUser()");
			System.out.println("Update Successfull...........");
		} catch (SQLException e) {
			e.printStackTrace();
		};
	}
}
