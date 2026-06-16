import java.util.HashMap;
import java.util.ArrayList;

class Client{
    private int id;
    private String fullName;
    private String driverLicense;

    public Client(int id, String fullName, String driverLicense){
        this.id = id;
        this.fullName = fullName;
        this.driverLicense = driverLicense;
    }

    public int getId(){
        return id;
    }

    public String getClientCode(){
        return "CLT-" + id;
    }

    public String getFullName(){
        return fullName;
    }

    public void setFullName(String fullName){
        this.fullName = fullName;
    }

    public String getDriverLicense(){
        return driverLicense
    }

    public void setDriverLicense(String driverLicense){
        this.driverLicense = driverLicense;
    }

    @Override
    public String toString(){
        return "Client{" + "id=" + getClientCode + ", fullname='" + fullName + "\'" + 
        ", driverLicense='" + driverLicense + "\'" + "}";
    }
}

class Car{
    private String plateNumber;
    private int clientid;
    private String model;
    private double dailyRate;
    private boolean available;

    public Car(String plateNumber, int clientid, String model, double dailyRate, boolean available){
        this.plateNumber = plateNumber;
        this.clientid = 0;
        this.model = model;
        this.dailyRate = dailyRate;
        this.available = available;
    }

    public String getPlateNumber(){
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber){
        this.plateNumber = plateNumber;
    }

    public int getClientId(){
        return clientid;
    }

    public void setClientId(int clientid){
        this.clientid = clientid;
    }

    public String getModel(){
        return model;
    }

    public void setModel(String model){
        this.model = model;
    }

    public double getDailyRate(){
        return dailyRate;
    }

    public void setDailyRate(double dailyRate){
        this.dailyRate = dailyRate;
    }

    public boolean isAvailable(){
        return available;
    }

    public void setAvailable(boolean available){
        this.available = available;
    }

    @Override
    public String toString(){
        return "Car{" + "plate number='" + plateNumber + "\'" + ", model='" + model + "\'" + 
        ", daily rate='" + dailyRate + ", available=" + available + ", client id=" + clientid + "}";
    }
}

class RentalEvent{
    private int id;
    private String plateNumber;
    private String type;
    private int days;
    private String notes;

    public RentalEvent(int id, String plateNumber, String type, int days, String notes){
        this.id = id;
        this.plateNumber = plateNumber;
        this.type = type;
        this.days = days;
        this.notes = notes;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getPlateNumber(){
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber){
        this.plateNumber = plateNumber;
    }

    public String getType(){
        return type;
    }

    public void setType(String type){
        this.type = type;
    }

    public String getDays(){
        return days;
    }

    public void setDays(String days){
        this.days = days;
    }

    public String getNotes(){
        return notes;
    }

    public void setNotes(String notes){
        this.notes = notes;
    }

    @Override
    public String toString(){
        return "Rental event{" + "id=" + id + ", plate number='" + plateNumber + "\'" + ", type='" 
        + type + "\'" + ", days=" + days + ", notes'" + notes + "\'" + "}";
    }
}