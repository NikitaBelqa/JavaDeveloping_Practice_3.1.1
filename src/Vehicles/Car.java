package Vehicles;

public class Car extends Vehicle {
    private String model;
    private String licence;
    private String color;
    private int year;
    private String ownerName;
    private String insuranceNumber;
    private String vehicleType;
    protected final String engineType = "Gas";

    public String vehicleType(){return "Car";}


    public Car(String model, String licence, String color, int year, String ownerName, String insuranceNumber, String engineType){
        super(model, licence, color, year, ownerName, insuranceNumber, engineType);
        this.setModel(model);
        this.setLicence(licence);
        this.setColor(color);
        this.setYear(year);
        this.setOwnerName(ownerName);
        this.setInsuranceNumber(insuranceNumber);
    }
}