package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JdbcSetup {

	public static void main(String[] args) {

		try {
			// 1.Driver Loading/ Register
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. Connection Establish
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Advjava", "root", "root");

			// 3. Statement create
			Statement st = con.createStatement();
			// 4.Result
			int n = st.executeUpdate("update student set marks=90 where sid=2");
			// 5.connection close
			st.close();
			con.close();

			if (n > 0) {
				System.out.println(n + " rows affected");
			} else {
				System.out.println("Something went wrong!!");
			}

		} catch (Exception e) {

			System.out.println(e);

		}

	}

}
