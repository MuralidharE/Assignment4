package com.day4.Interface;

public class Car implements Rentable{

	private String brand;
	private double dailyRate = 1000.0;
	
	public Car(String brand) {
		this.brand= brand;
	}

	@Override
	public double calculateRent(int days) {
		return days * dailyRate;
	}

	@Override
	public void displayDetails() {
		System.out.println("Car Brand: "+ brand);
		//System.out.println("Total rent for 3 days: ");
		
	}

}
