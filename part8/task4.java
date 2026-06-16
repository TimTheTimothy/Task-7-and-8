package main;

import model.Member;
import service.FitnessService;

import java.util.Scanner;

public class Main{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        FitnessService service = new FitnessService();

        while (true){

            System.out.println("\n=== FITNESS CLUB ===")
            System.out.println("1. Add member")
            System.out.println("2. Get membership")
            System.out.println("3. Record an entry")
            System.out.println("4. Record an exit")
            System.out.println("5. Froze membership")
            System.out.println("6. Membership information")
            System.out.println("7. Visit history")
            System.out.println("0. Exit")

            int choice = sc.nextInt();
            scanner.nextLine();

            switch (choice){

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    service.addMember(
                        new Client(id, name, phone)
                    );
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    int memberId = sc.nextLine();

                    System.out.print("Cost: ");
                    double fee = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Plan(BASIC/PREMIUM/VIP): ");
                    String plan = sc.nextDouble();

                    service.createMembership(
                        new Client(memberId, plan, fee)
                    );
                    break;

                case 3:
                    System.out.print("Card number: ");
                    service.recordEntry(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Card number: ");
                    service.recordExit(sc.nextLine());
                    break;

                case 5:
                    System.out.print("Card number: ");
                    String card = sc.nextLine();

                    System.out.print("Reason: ")
                    String reason = sc.nextLine();

                    service.reportDamage(card, reason);
                    break;

                case 6:
                    System.out.print("Card number: ");
                    service.showMembershipInfro(sc.nextLine());
                    break;
                case 7:
                    System.out.print("Card number: ");
                    service.showVisitHistory(sc.nextLine());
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