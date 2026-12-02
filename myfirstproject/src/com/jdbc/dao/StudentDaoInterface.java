package com.jdbc.dao;

import com.jdbc.model.Student;

public interface StudentDaoInterface {
	
	public String insertStudent(Student s);
	public void getAllStudents();
	public String deleteById(int sid);
	public String getStudentById(int sid);
	public String updateStudentById(int sid,Student s);

}
