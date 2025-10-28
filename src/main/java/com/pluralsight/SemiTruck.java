package com.pluralsight;

public class SemiTruck extends Vehicle{
    private boolean isFridge;

    public SemiTruck(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, String fuelType, double price, boolean isFridge) {
        super(color, numberOfPassengers, cargoCapacity, fuelCapacity, fuelType, price);
        this.isFridge = isFridge;
    }
}
