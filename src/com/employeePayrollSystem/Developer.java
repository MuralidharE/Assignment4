package com.employeePayrollSystem;

public class Developer extends Employee{

	public Developer(String name, double salary) {
		super(name, salary);
		// TODO Auto-generated constructor stub
	}

	public double calcBonus() {
		return getSalary() * 0.07;
	}
}
