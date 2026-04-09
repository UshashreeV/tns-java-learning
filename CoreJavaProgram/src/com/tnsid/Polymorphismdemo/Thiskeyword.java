package com.tnsid.Polymorphismdemo;

class Person{
	private String name;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void display() {
		System.out.println("Name:"+name);
	}
}
public class Thiskeyword {
	public static void main(String[] args) {
		Person p=new Person();
		p.setName("Shree");
		p.getName();
		p.display();
	}
}
