package com.tnsid.Inheritance;

public class Mutilevel {
		
	String name="Shree";
	int age=78;
	
	void write() {
		System.out.println("Studying");
	}
}
	
	 class Son extends Mutilevel{
		
		int money=8765;
		
		void read() {
			System.out.println("");
		}
}
