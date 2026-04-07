package com.tnsif.Scannerclassdemo;

public class TaxCalculation {
	public void CalculateTax(Person p) {
		if(p.getIncome()<15000) {
			p.setTax(0);
		}
		else if(p.getIncome()<=15000&&p.getIncome()<50000) {
			p.setTax(5);
		}
		else {
			p.setTax(10);
		}
	}

}
