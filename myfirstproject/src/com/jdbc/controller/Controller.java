package com.jdbc.controller;

import com.jdbc.dao.StudentDao;
import com.jdbc.model.Student;

public class Controller {

	public static void main(String[] args) {
	StudentDao sd=new StudentDao();
	Student s=new Student();
//	s.setSid(109);
	s.setSname(" sai venkatesh ");
	s.setMarks(99);
//	String status= sd.insertStudent(s);
//	if(status.equals("success")) {
//		System.out.println("row inserted successfully");
//	}
//	else {
//		System.out.println("some thing went wrong");
//	}
//	sd.deleteById(1);
	sd.updateStudentById(101, s);
	System.out.println("---------------------");
	sd.getAllStudents();

		
	
	}

}
