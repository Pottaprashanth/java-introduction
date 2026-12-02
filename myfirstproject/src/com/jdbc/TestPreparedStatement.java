package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestPreparedStatement {

	public static void main(String[] args) {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Advjava","root","root");
//		String create="insert into student values(?,?,?)";
		String retrive="select * from student where=?";
		PreparedStatement pt=con.prepareStatement(retrive);
		pt.setInt(1,103);
//		pt.setString(2, "shiva");
//		pt.setInt(3, 100);
		ResultSet rs=pt.executeQuery();
		System.out.println(rs + " Rows affected");
		con.close();
		pt.close();
	} catch (Exception e) {
		System.out.println(e);
	}

	}

}
