package com.tnsid.Interfacedemo;

interface Smarttv{
	void visual();
}
class Smartdisplay implements Smarttv{

	@Override
	public void visual() {
		System.out.println("Movie");
		
	}
	
}

public class Functionalinterface {
	public static void main(String[] args) {
		Smartdisplay d=new Smartdisplay();
		d.visual();
	}

}
