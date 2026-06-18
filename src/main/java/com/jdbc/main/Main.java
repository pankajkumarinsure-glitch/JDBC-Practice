package com.jdbc.main;

import com.jdbc.userDAO.UserDao;
import com.jdbc.userModel.UserModel;

public class Main {

	public static void main(String[] args) {
		UserDao udao = new UserDao();
		
		UserModel user = new UserModel(509, 12000000, "Pankaj", "male");
		UserModel u = new UserModel(809, 345667670, "Chhotu", "male");
		
		udao.saveUser(user);
		udao.saveUser(u);
		System.out.println("Transaction Complete......");

	}

}
