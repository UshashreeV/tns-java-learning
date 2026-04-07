package com.tnsif.Scannerclassdemo;

import java.util.Scanner;
public class Scannerdemo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the person name");
		String name=sc.next();
		System.out.println("enter the income");
		int income=sc.nextInt();
		
		Person pp=new Person();
		pp.setName(name);
		pp.setIncome(income);
		
		TaxCalculation t=new TaxCalculation();
		t.CalculateTax(pp);
		
		System.out.println("after tax calculation");
		
		System.out.println(pp);
	}
	}
		

