package com.pluralsight;

public class VehiclesApp {
    public static void main(String[] args) {

        Car fordExplorer = new Car();
        SemiTruck macTruck = new SemiTruck();
        Moped littleScooter = new Moped();
        Hovercraft swampMaster = new Hovercraft();

        fordExplorer.setColor("Jet Black");
        macTruck.setColor("Hydrant Red");
        littleScooter.setColor("Sky Blue");
        swampMaster.setColor("Hunter Green");

        fordExplorer.setNumberOfPassengers(4);
        macTruck.setNumberOfPassengers(2);
        littleScooter.setNumberOfPassengers(1);
        swampMaster.setNumberOfPassengers(7);
    }
}
