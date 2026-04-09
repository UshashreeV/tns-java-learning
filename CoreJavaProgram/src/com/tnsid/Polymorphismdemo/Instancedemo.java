package com.tnsid.Polymorphismdemo;

	class Person{
	
}class Employee extends Person{
	
}class Manager extends Employee{
	
}

public class Instancedemo {
	public static void main(String[] args) {
		Person p=new Person();
		Employee e=new Employee();
		Manager m=new Manager();
		System.out.println("p is the instance of Person");
		System.out.println("e is the instance of Employee");
		System.out.println("m is the instance of Manager");
	}
}
