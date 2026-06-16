package serivce;

import model.Member;
import model.Membership;
import model.Visit;

import java.util.ArrayList;
import java.uitl.HashMap;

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