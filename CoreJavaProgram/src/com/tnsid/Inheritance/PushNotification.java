package com.tnsid.Inheritance;

public class PushNotification extends Notification {
		
	String mess="push notification";
	
	void dis() {
		System.out.println("child:" +  super.mess);
		System.out.println("parent:"+mess);
	}
	
	public static void main(String[] args) {
		PushNotification p=new PushNotification();
		p.dis();
	}
}
