package app;

import Vehicles.ElectricCar;
import Vehicles.Vehicle;
import Vehicles.Car;

public class TestCar {
    public static void main(String[] args){

        Car car1 = new Car("Toyota", "8991332",
                "Black", 2005, "Nick",
                "556", "Combution");
        System.out.println(car1);

        ElectricCar car2 = new ElectricCar("Tesla", "78578345",
                "White", 2013, "Kim",
                "775", "Electric");
        System.out.println(car2);
        System.out.println(car2.getBatteryCapacity());
    }
}