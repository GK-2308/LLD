package StrategyPattern.Strategy;

public class SportDriveStrategy implements DriveStrategy {

    @Override
    public void drive() {
        System.out.println("Driving with sport mode activated.");
    }
    
}
