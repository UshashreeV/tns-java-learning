package com.tnsid.constructordemo;

public class ConExample {
	
	ConExample(){     //constructor
		System.out.println("default con");
	}
	ConExample(int r){
		System.out.println("1 para");
	}
	ConExample(int a,String b){
		System.out.println("2 parameter");
	}
	ConExample(int s,int b,int d){
		System.out.println("3 parameters");
	}
	
	public static void main(String[] args) {
		ConExample c=new ConExample();
		ConExample c1=new ConExample(1,"usha");
		ConExample c2=new ConExample(1);
		ConExample c3=new ConExample(1,3,4);

	}

}
