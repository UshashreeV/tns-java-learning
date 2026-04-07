package com.tnsid.constructordemo;

public class Student {
	
	private String name;
	private String stdid;
	private int age;
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setId(String stdid) {
		this.stdid=stdid;
	}
	public String getId() {
		return stdid;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
	
	@Override
	public String toString() {
		return "Student Name:" +name+"Student Id:"+stdid +"Age:"+age;
	}
}
