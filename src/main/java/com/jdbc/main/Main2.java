package com.jdbc.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.userDAO.UserDao2;
import com.jdbc.userModel.UserModel;

public class Main2 {

	public static void main(String[] args) throws SQLException {
//		String url = "jdbc:mysql://localhost:3306/maldah";
//		String userNamme = "root";
//		String password = "ROOT";
//		
//		Connection conn = DriverManager.getConnection(url, userNamme, password);
//		System.out.println(conn);
//		
//		Statement statement = conn.createStatement();
//		statement.executeUpdate("insert into employee values(10, 'Krishna', 'male', 8988700)");
		
		UserDao2 userDao = new UserDao2();
		UserModel umodel = new UserModel();
		//UserModel umodel = new UserModel();
		//userDao.insertUser(umodel);
				
		umodel.setId(13);
		umodel.setName("Kanhaiya");
		umodel.setSalary(78665544);
		
		userDao.updateUser(umodel);
		
		System.out.println("tran...Com.....");
		

	}

}
