package com.tnsid.abstractiondemo;

abstract class Demo{
	public void calling() {
		System.out.println("calling");
	}
	public abstract void AllIntegration();
}
class Test1 extends Demo{

	@Override
	public void AllIntegration() {
		System.out.println("Hello!...");
		
	}
	
}
public class Abstractiondemo {
	public static void main(String[] args) {
		Test1 t=new Test1();
		t.AllIntegration();
	}

}
