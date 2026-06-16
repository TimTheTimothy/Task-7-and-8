package serivce;

import model.Member;
import model.Membership;
import model.Visit;

import java.util.ArrayList;
import java.uitl.HashMap;
import java.util.Scanner;

//Task 1

class Member{
    private int id;
    private String fullName;
    private String phone;

    public Member(int id, String fullName, String phone){
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        if(id > 0){
            this.id = id;
        }
    }

    public String getFullName(){
        return fullName;
    }

    public void setFullName(String fullName){
        this.fullName = fullName;
    }

    public String getPhone(){
        return phone;
    }

    public void setPhone(String phone){
        this.phone = phone;
    }

    @Override
    public String toString(){
        return "Member{" + "id=" + getMemberCode + ", fullname='" + fullName + "\'" + 
        ", phone='" + phone + "\'" + "}";
    }
}

class Membership{
    private String cardNumber;
    private int memberId;
    private String planType;
    private double monthlyFee;
    private boolean active;

    public Membership(String cardNumber, int memberId, String planType, double monthlyFee, boolean active){
        this.cardNumber = cardNumber;
        this.memberId = memberId;
        this.planType = planType;
        this.monthlyFee = monthlyFee;
        this.active = active;
    }

    public String getCardNumber(){
        return cardNumber;
    }

    public void setCardNumber(String cardNumber){
        this.cardNumber = cardNumber;
    }

    public int getMemberId(){
        return memberId;
    }

    public void setMemberId(int memberId){
        if(memberId > 0){
            this.memberId = memberId;
        }
    }

    public String getPlanType(){
        return planType;
    }

    public void setPlanType(String planType){
        this.planType = planType;
    }

    public double getMonthlyFee(){
        return monthlyFee;
    }

    public void setMonthlyFee(double monthlyFee){
        if(monthlyFee > 0){
            this.monthlyFee = monthlyFee;
        }
    }

    public boolean isActive(){
        return active;
    }

    public void setActive(boolean active){
        this.active = active;
    }

    @Override
    public String toString(){
        return "Membership{" + "card number='" + cardNumber + "\'" + ", member Id='" + memberId + 
        ", plan type='" + planType + "\'" + ", monthly fee=" + monthlyFee + ", active=" + active + "}";
    }
}

class Visit{
    private int id;
    private String cardNumber;
    private String type;
    private int duration;
    private String notes;

    public Visit(int id, String cardNumber, String type, int duration, String notes){
        this.id = id;
        this.cardNumber = cardNumber;
        this.type = type;
        this.duration = duration;
        this.notes = notes;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        if(id > 0){
            this.id = id;
        }
    }

    public String getCardNumber(){
        return cardNumber;
    }

    public void setCardNumber(String cardNumber){
        this.cardNumber = cardNumber;
    }

    public String getType(){
        return type;
    }

    public void setType(String type){
        this.type = type;
    }

    public int getDuration(){
        return duration;
    }

    public void setDuration(int duration){
        if(duration >= 0){
            this.duration = duration;
        }
    }

    public String getNotes(){
        return notes;
    }

    public void setNotes(String notes){
        this.notes = notes;
    }

    @Override
    public String toString(){
        return "Visit{" + "id='" + id + ", card number='" + cardNumber + "\'" + 
        ", type='" + type + "\'" + ", duration=" + duration + ", notes=" + notes + "\'" + "}";
    }
}

// Task 2 and 3

public class FitnessService{

    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<Membership> membership = new ArrayList<>();
    private ArrayList<Visit> visits = new ArrayList<>();

    private HashMap<String, Membership> membershipMap = new HashMap<>();

    private int visitId = 1;

    public void addMember(Member member){
        if(member == null){
            System.out.println("No member found.");
            return;
        }

        members.add(members);
        System.out.println("Member was added.");
    }

    public void createMembership(int memberId, String planType, double fee){
        if(fee <= 0){
            System.out.println("The fee must be over 0.");
            return;
        }

        Member member = findMemberById(memberId);

        if(member == null){
            System.out.println("Member wasn't found.");
            return;
        }

        String cardNumber = "FIT-" + memberId;

        Membership membership = new Membership(cardNumber, memberId, planType, fee, true);

        membership.add(membership);
        membershipMap.put(cardNumber, membership);

        System.out.println("Membership created: " + cardNumber);
    }

    public void recordEntry(String cardNumber){

        Membership membership = membershipMap.get(cardNumber);

        if(membership == null){
            System.out.println("Membership wasn't found.");
            return;
        }

        if(!membership.isActive()){
            System.out.println("Membership is frozen.");
            return;
        }

        visits.add(new Visit(visitId++, cardNumber, "ENTRY", 0, "Enter"));

        System.out.println("Entrence registered.");
    }

    public void freezeMembership(String cardNumber, String reason){
        
        Membership membership = membershipMap.get(cardNumber);

        if(membership == null){
            System.out.println("Membership wasn't found.");
            return;
        }

        membership.setActive(false);

        visits.add(new Visit(visitId++, cardNumber, "FREEZE", 0, reason));

        System.out.println("Membership is frozen.")
    }

    public void getMembershipInfo(String cardNumber){
        
        Membership membership = membershipMap.get(cardNumber);

        if(membership == null){
            System.out.println("Membership wasn't found.");
            return;
        }

        System.out.println(membership);
    }

    public void showVisitHistory(String cardNumber){

        boolean found = false;

        for(Visit visit : visits){
            if(visit.getCardNumber().equals(cardNumber)){
                System.out.println(visit);
                found = true;
            }
        }

        if(!found){
            System.out.println("History is nonexistent.");
        }
    }

    public double getTotalIncome(){

        double total = 0;

        for(Membership membership : memberships){
            if(membership.isActive()){
                total += membership.getMonthlyFee();
            }
        }

        return total;
    }

    public void membersWithMoreThanNVisits(int n){
            for(Member member : members){

                int count = 0;

                String card = "FIT-" + member.getId();

                for(Visit visit : visits){
                    if(visit.getCardNumber().equals(card) && visit.getType().equals("ENTRY")){
                        count++;
                    }
                }

            }

        if(count > n){
            System.out.println(member);
        }
    }
}

public void mostActiveMember(){

    Member bestMember = null;
    int maxVisits = 0;

    for (Member member : members){

        int count = 0;

        String card = "FIT-" + members.getId();

        for(Visit visit : visits){
            if(visit.getCardNumber().equals(card) && visit.getType().equals("ENTRY")){
                count++;
            }
        }

        if(count > maxVisits){
            maxVisits = count;
            bestMember = member;
        }
    }

    if(bestMember != null){
        System.out.println("Most active:");
        System.out.println(bestMember);
        System.out.println("Visits: " + maxVisits);
    }else{
        System.out.println("No data.");;
    }
}

private Member findMemberById(int id){
    for(Member member : members){
        if(member.getId() == id){
            return member;
        }
    }
    return null;
}

// Task 4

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