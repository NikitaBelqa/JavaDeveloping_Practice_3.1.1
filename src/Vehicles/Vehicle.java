package Vehicles;

public abstract class Vehicle {
    private String model;
    private String licence;
    private String color;
    private int year;
    private String ownerName;
    private String insuranceNumber;

    protected String engineType;

    public Vehicle(String Model, String Licence, String Color, int Year, String Name, String iN, String Engine){
        this.model = Model;
        this.licence = Licence;
        this.color = Color;
        this.year = Year;
        this.ownerName = Name;
        this.insuranceNumber = iN;
        this.engineType = Engine;
    }

    abstract String vehicleType();

    public String getModel(){return "Model: " + model;}
    public String getLicence(){return "Licence: " + licence;}
    public String getColor(){return "Color: " + color;}
    public String getYear(){return "Year: " + year;}
    public String getOwnerName(){return "Owner name: " + ownerName;}
    public String getInsuranceNumber(){return "Insurance number: " + insuranceNumber;}
    public String getEngineType(){  return "Engine type: " + engineType;}

    @Override
    public String toString(){
        return this.getModel() + "\n" +
                this.getLicence() + "\n" +
                this.getColor() + "\n" +
                this.getYear() + "\n" +
                this.getOwnerName() + "\n" +
                this.getInsuranceNumber() + "\n" +
                this.getEngineType();
    }

    public void setModel(String Model){this.model = Model;}
    public void setLicence(String Licence){this.licence = Licence;}
    public void setColor(String Color){this.color = Color;}
    public void setYear(int Year){this.year = Year;}
    public void setOwnerName (String name){ this.ownerName = name;}
    public void setInsuranceNumber(String number){  this.insuranceNumber = number;}
}