package com.casestudy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BugTrackingApp {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	List<Bug> bugs=new ArrayList<Bug>();
	while(true) {
		System.out.println("======== Bug Tracking App ========");
		System.out.println("1. Add Bug");
		System.out.println("2. Display All Bugs");
		System.out.println("3. Remove Bug");
		System.out.println("4. Upadte Bug Priority");
		System.out.println("5. Exit");
		System.out.println("Enter Your Choice:");
		int choice=sc.nextInt();
		switch (choice) {
		case 1: {
			
			System.out.println("Enter Bug ID:");
			int id=sc.nextInt();
			sc.nextLine();
			boolean dublicate=false;
			for(Bug b:bugs) {
				if(b.bugId==id) {
					dublicate=true;
					break;
				}
			}
			if(dublicate) {
				System.out.println("Bug ID already exists!");
			}else {
				System.out.println("Enter Bug Name:");
				String name=sc.nextLine();
				
				System.out.println("Enter priority:");
				String priority=sc.nextLine();
				Bug b=new Bug(id,name,priority);
				bugs.add(b);
				System.out.println("Bug added successfully");
			}
			break;
		}
			case 2:{
				
				if(bugs.isEmpty()) {
					System.out.println("No bugs available");
				}else {
					for(Bug b: bugs) {
						System.out.println(b);
					}
				}
			}
			break;
			case 3:{
				System.out.println("Enter Bug ID to remove:");
				int removeId=sc.nextInt();
				boolean removed= false;
				for(int i=0;i<bugs.size();i++) {
					if(bugs.get(i).bugId==removeId) {
						bugs.remove(i);
						removed=true;
						break;
					}
				}
				if(removed) {
					System.out.println("Bug removerd successfully");
				}else {
					System.out.println("Bug ID not found");
				}
			}
			break;
			case 4:{
				System.out.println("Enter Bug ID to update:");
				int updateId=sc.nextInt();
				sc.nextLine();
				boolean updated=false;
				for(Bug b: bugs) {
					if(b.bugId==updateId) {
						System.out.println("Enter New Priority:");
						b.priority=sc.nextLine();
						updated=true;
						break;
					}
				}
				if(updated) {
					System.out.println("Priority updated successfully");
				}else {
					System.out.println("Bug ID not found");
				}
			}
			break;
			case 5:
			{
				System.out.println("Thank you!!");
				sc.close();
				return;
			}
		
		default:
			System.out.println("Invalid choice");
		}
	}
}

}
