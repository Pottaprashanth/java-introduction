package com.fileIO;


import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

	public static void main(String[] args) {
		FileWriter fw;
		try {
			fw = new FileWriter("C:\\Users\\HP\\OneDrive\\Desktop\\Files\\student2.txt");
			fw.write("Student name: Prashanth1");
			fw.close();
		} catch (IOException e) {
	
			e.printStackTrace();
		}
	

	}

}
