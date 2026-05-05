package com.day4.Interface;

public class Bike implements Rentable{
	private String brand;
	private double dailyRate = 400.0;
	
	public Bike(String brand) {
		this.brand= brand;
	}

	@Override
	public double calculateRent(int days) {
		double total = days * dailyRate;
		return total;
	}

	@Override
	public void displayDetails() {
		System.out.println("Bike Brand: "+ brand);
		
	}

}
