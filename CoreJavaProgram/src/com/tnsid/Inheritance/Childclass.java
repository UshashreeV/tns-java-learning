package com.tnsid.Inheritance;

public class Childclass extends Singlelevel{
	String cycle="Blue";
	
	void read() {
		System.out.println("Java");
	}
	
public static void main(String[] args) {
	Childclass c=new Childclass();
	System.out.println(c.money);
	System.out.println(c.car);
	c.drink();
}	
}
