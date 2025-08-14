package StrategyPattern;

public class Main {
    public static void main(String[] args) {
        Vehicle sportsVehicle = new SportsVehicle();
        sportsVehicle.drive(); // Output: Driving with sport mode activated.

        Vehicle goodsVehicle = new GoodsVehicle();
        goodsVehicle.drive(); // Output: Normal Drive capability.
    }
}
// we use strategy pattern when child`s of a class have different implementations of a method, but the method signature is the same.
// In this case, we have two types of vehicles: SportsVehicle and GoodsVehicle, each with its own driving strategy.
// The Vehicle class uses a DriveStrategy interface to define the driving behavior, allowing for flexible and interchangeable strategies.
// we can easily add new driving strategies without modifying the Vehicle class, adhering to the Open/Closed Principle of SOLID design principles.
// so by this we avoid repetition of code and we can add new strategies without changing the existing code.