package com.example;

public class App1 {
	int age;
	String name;
	
	public App1() {
		
		System.out.println("Default");
	}
	
	public App1(int age,String name) {
		this.age=age;
		this.name=name;
	}
	public void show() {
		System.out.println("Age::"+age+"Name::"+name);
		
	}

	public static void main(String[] args) {
		App1 obj1=new App1();
		App1 obj2=new App1(22,"Kunal");
		
		obj2.show();

	}

}
