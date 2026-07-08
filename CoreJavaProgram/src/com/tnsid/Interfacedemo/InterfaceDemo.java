package com.tnsid.Interfacedemo;


interface Smartdevice {
	void turnOn();
	void turnOff();
	

}
class Smartlight implements Smartdevice{

	@Override
	public void turnOn() {
		System.out.println("On");
		
	}

	@Override
	public void turnOff() {
		System.out.println("Off");
		
	}
	
}public class InterfaceDemo{
	public static void main(String[] args) {
		Smartlight s=new Smartlight();
		s.turnOn();
		s.turnOff();
	}
}

