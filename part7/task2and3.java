import java.uitl.ArrayList;
import java.uitl.HashMap;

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