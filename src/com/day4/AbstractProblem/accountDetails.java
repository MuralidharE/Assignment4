package com.day4.AbstractProblem;

public abstract class accountDetails {
	double balence;
	
	public void deposit(double amount) {
		balence += amount;
	}
	public abstract double calculateInterest();
}
