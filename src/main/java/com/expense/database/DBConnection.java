package com.expense.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	public static Connection getConnection() {

		try {

			String url = "jdbc:mysql://localhost:3306/expense_manager";

			String user = "root";
			String password = "";

			Connection conn = DriverManager.getConnection(url, user, password);

			System.out.println("Connected");

			return conn;

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}