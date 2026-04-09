package com.tnsid.Polymorphismdemo;

class A{
	A(String name){       
		
		System.out.println("Name:"+name);
	} 
	A(int age,String job){            //constructor overloading
		System.out.println("Age:"+age +"Job:"+job);
	}
}

public class Costructoroverloading {
	public static void main(String[] args) {
		A obj=new A("Shree");
		A obj1=new A(21,"Developer");
	}

}
