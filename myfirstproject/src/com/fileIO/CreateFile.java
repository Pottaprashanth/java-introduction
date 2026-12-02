package com.fileIO;

import java.io.File;
import java.io.IOException;

public class CreateFile {

	public static void main(String[] args) throws IOException {
	File f=new File("C:\\Users\\HP\\OneDrive\\Desktop\\Files\\student.txt");
	
	if(f.createNewFile()) {
		System.out.println("File Created Successfully");
	}
	else {
		System.out.println("File Already Exists");
	}
	}

}
