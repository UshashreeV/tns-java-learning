package com.tnsid.Inheritance;

public class Mother extends Son{
	
	String hobby="Dance";
	
	void dance() {
		System.out.println("Dancing");
	}
	
	public static void main(String[] args) {
		Mother m=new Mother();
		System.out.println(m.money);
		m.dance();
		
		
	}
}
