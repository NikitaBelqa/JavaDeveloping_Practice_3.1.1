package Vehicles;

public class ElectricCar extends Car implements ElectricVehicle{
    private int batteryCapacity = 7777;
    protected final String engineType = "Electricity";
    private String vehicleType;

    public ElectricCar(String model, String licence, String color, int year, String ownerName, String insuranceNumber, String engineType){
        super(model, licence, color, year, ownerName, insuranceNumber, engineType);
        this.setModel(model);
        this.setLicence(licence);
        this.setColor(color);
        this.setYear(year);
        this.setOwnerName(ownerName);
        this.setInsuranceNumber(insuranceNumber);
    }

    // @Override
    public String vehicleType(){return "electric bus";};
//    @Override
    public void setBatteryCapacity(int num){    this.batteryCapacity = num;}

    public String getEngineType(){  return engineType;}
    public int getBatteryCapacity(){    return batteryCapacity;}

}