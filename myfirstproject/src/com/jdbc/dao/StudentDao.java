package com.jdbc.dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.jdbc.model.Student;
import com.jdbc.utility.DBConnection;

public class StudentDao implements StudentDaoInterface {
	String status = "fail";

	@Override
	public String insertStudent(Student s) {
		Connection con = null;

		try {
			con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");
			ps.setInt(1, s.getSid());
			ps.setString(2, s.getSname());
			ps.setInt(3, s.getMarks());

			int n = ps.executeUpdate();
			if (n > 0) {
				status = "success";
			}
			return status;

		} catch (Exception e) {
			System.out.println(e);

		}
		return status;

	}

	@Override
	public void getAllStudents() {
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from student");
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				System.out.println("| " + rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getInt(3) + " | ");
				System.out.println("---------------------");
			}

		} catch (Exception e) {
			System.out.println(e);

		}

	}

	@Override
	public String deleteById(int sid) {
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("delete from student where sid=?");
			ps.setInt(1, sid);
			int n = ps.executeUpdate();

			if (n > 0) {
				status = "success";
			}
		} catch (Exception e) {

		}
		return status;
	}

	@Override
	public String getStudentById(int sid) {
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from student where sid=?");
			ps.setInt(1, sid);
			ResultSet n = ps.executeQuery();
			int count = 0;
			while (n.next()) {
				count++;
			}
			if(count>0) {
				status="success";
			}

		} catch (Exception e) {

		}
		return status;
	}

	@Override
	public String updateStudentById(int sid, Student s) {

		try {
			Connection con = DBConnection.getConnection();
			String st = this.getStudentById(sid);
			if (st.equals("success")) {
				PreparedStatement ps = con.prepareStatement("update  student set sname=?,marks=? where sid=?");
				ps.setString(1, s.getSname());
				ps.setInt(2, s.getMarks());
				ps.setInt(3, sid);
				int n = ps.executeUpdate();
				if (n > 0) {
					status = "success";
				}
			}

		} catch (Exception e) {

		}
		return status;
	}

}
