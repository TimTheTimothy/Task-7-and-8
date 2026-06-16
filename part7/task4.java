import java.util.Scanner;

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
                    Strint license = sc.nextLine();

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
                    Strint rate = sc.nextDouble();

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