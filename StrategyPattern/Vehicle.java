package StrategyPattern;

import StrategyPattern.Strategy.DriveStrategy;

public class Vehicle {
    DriveStrategy driveObject;

    Vehicle(DriveStrategy driveObject) {// this is known as constructor injection
        this.driveObject = driveObject;
    }
    public void drive() {
        driveObject.drive();
    }
}
