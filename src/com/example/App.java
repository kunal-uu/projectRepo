package com.example;
import java.util.*;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your Emp ID : ");
		int eid=sc.nextInt();
		System.out.print("Enter your Emp name : ");
		String ename=sc.next();
		System.out.print("Enter your Emp Salary : ");
		double salary=sc.nextDouble();
		
		System.out.println("EID::"+eid);
		System.out.println("Ename::"+ename);
		System.out.println("Salary::"+salary);
		
		

	}

}
