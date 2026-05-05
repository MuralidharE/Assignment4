package com.day4.Interface;

public class VehicleRentalMain {

	public static void main(String[] args) {
		Car myCar = new Car("BYD");
		myCar.displayDetails();
		System.out.println("Total rent: "+ myCar.calculateRent(5));

		Bike myBike = new Bike("Tiump");
		myBike.displayDetails();
		System.out.println("Total rent: "+ myBike.calculateRent(5));
	}

}
