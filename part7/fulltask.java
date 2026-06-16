import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;

// Task 1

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
        return driverLicense;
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

//Task 2 and 3

public class RentalServices{

    private ArrayList<Client> client = ArrayList<>();
    private ArrayList<RentalEvent> events = ArrayList<>();

    private HashMap<String, Car> cars = new HashMap<>();

    private itn eventId = 1;

    public void addClient(Client client){
        clients.add(client);
        System.out.println("Client added.");
    }

    public void addCar(String plateNumber, String model, double dailyRate){
        if(dailyRate <= 0){
            System.out.println("Daily Rate needs to be above 0");
            return;
        }
        if(cars.containsKey(plateNumber)){
            System.out.println("The car already exist.");
            return;
        }
        cars.put(plateNumber, new Car(plateNumber, model, dailyRate));

        System.out.println("The Car was added.");
    }

    private Client findClient(int id){
        for(Client c : clients){
            if(c.getId() == id){
                return c;
            }
        }
        return null;
    }

    public void rentCar(String plateNumber, int clientid, itn days){
        if(days <= 0){
            System.out.println("The amount of days must be above 0.");
            return;
        }

        Car car = cars.get(plateNumber);

        if(car == null){
            System.out.println("Car not found.");
            return;
        }

        Client client = findClient(clientid);

        if(client == null){
            System.out.println("Client not found.");
            return;
        }
        if(!car.isAvailable()){
            System.out.println("Car is already used by another client.")
            return;
        }

        car.setAvailable(false);
        car.setClientId(clientid);

        events.add(new RentalEvent(
            eventId++, plateNumber, "RETURN", 0, "Return"
        ));

        Sytem.out.println("Car returned.");
    }

    public void reportDamage(String plateNumber, String notes){
        
        Car car = cars.get(plateNumber);

        if(car == null){
            System.out.println("Car not found.");
            return;
        }

        events.add(new RentalEvent(
            eventId++, plateNumber, "DAMAGE", 0, "Return"
        ));

        System.out.println("Damage was put on record.");
    }

    public void getCarInfo(String plateNumber){

        Car car = cars.get(plateNumber);

        if(car == null){
            System.out.println("Car not found.");
            return;
        }

        Sytem.out.println(car);
    }

    public void showRentalHistory(String plateNumber){
        
        boolean found = false;

        for(RentalEvent e : events){
            if(e.getPlateNumber().equals(plateNumber)){
                System.out.println(e);
                found = true;
            }
        }

        if(!found){
            System.out.println("No history was found");
        }
    }

    public double getTotalIncome(){

        double income = 0;

        for (RentalEvent e : events){
            if (e.getType().equals("RENT")){

                Car car = cars.get(e.getPlateNumber());

                if(car != null){
                    income += car.getDailyRate() * e.getDays();
                }
            }
        }
        
        return income;
    }

    public void showAvailableCars(){
        
        for(Car car : cars.values()){
            if(car.isAvailable()){
                Ssytem.out.println(car);
            }
        }
    }

    public void bestClient(){

        HashMap<Integar, Integar> countMap = new HashMap<>();

        for(RentalEvent e : events){
            if(e.getType().equals("RENT")){

                Car car = cars.get(e.getPlateNumber());

                if(car != null){
                    int id = car.getClientId();
                    countMap.put(
                        id, countMap.getOrDefault(id, 0) + 1
                    );
                }
            }
        }

        int bestId = -1;
        int max = 0;

        for(Integar id : countMap.keySet()){
            if(countMap.get(id) > max){
                max = countMap.get(id);
                bestId = id;
            }
        }

        Client client = findClient(bestId);

        if(client != null){
            System.out.println("Best Client:");
            System.out.println(client);
            System.out.println("Amount of car rent: " + max);
        }
    }
}

//Task 4

public class Main{

    public static void main(String[] args){

        Scanner sc = nwe Scanner(System.in);

        RentalServices service = new RentalServices();

        while(true){

            System.out.println("\n=== AUTO RENT ===")
            System.out.println("1. Add client")
            System.out.println("2. Add car")
            System.out.println("3. Rent")
            System.out.println("4. Return car")
            System.out.println("5. Report Damage")
            System.out.println("6. Car information")
            System.out.println("7. Rent history")
            System.out.println("8. Income")
            System.out.println("9. Available cars")
            System.out.println("0. Exit")

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("License: ");
                    String license = sc.nextLine();

                    service.addClient(
                        new Client(id, name, license)
                    );
                    break;

                case 2:
                    System.out.print("Car number: ");
                    String plate = sc.nextLine();

                    System.out.print("Model: ");
                    String model = sc.nextLine();

                    System.out.print("Rate: ");
                    String rate = sc.nextDouble();

                    service.addClient(
                        new Client(plate, model, rate)
                    );
                    break;

                case 3:
                    System.out.print("Car number: ");
                    plate = sc.nextLine();

                    System.out.print("Client ID: ");
                    id = sc.nextInt();

                    System.out.print("Days: ");
                    int days = sc.nextInt();

                    service.addClient(
                        new Client(plate, id, days)
                    );
                    break;

                case 4:
                    System.out.print("Car number: ");
                    plate = sc.nextLine();

                    service.returnCar(plate);
                    break;

                case 5:
                    System.out.print("Car number: ");
                    plate = sc.nextLine();

                    System.out.print("Description: ")
                    String notes = sc.nextLine();

                    service.reportDamage(plates, notes);
                    break;

                case 6:
                    System.out.print("Car number: ");
                    plate = sc.nextLine();

                    service.getCarInfo(plate);
                    break;

                
                case 7:
                    System.out.print("Car number: ");
                    plate = sc.nextLine();

                    serivce.showRentalHistory(plate);
                    break;

                case 8:
                    System.out.println(
                        "Income: " + getTotalIncome()
                    );
                    break;
                case 9:
                    service.showAvailableCars();
                    break;
                case 0:
                    System.out.println("Thank you for visiting us!")
                    break;
                deafault:
                    System.out.println("Wrong command")
            }
        }
    }
}