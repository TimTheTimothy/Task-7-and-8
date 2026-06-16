package model;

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