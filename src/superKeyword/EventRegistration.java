package superKeyword;

import java.util.Scanner;

public class EventRegistration {
   String name;
    String nameOfEvent;
   double  registrationFee;

   EventRegistration(String name, String nameOfEvent) {
       this.name = name;
       this.nameOfEvent = nameOfEvent;
   }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNameOfEvent() {
        return nameOfEvent;
    }

    public void setNameOfEvent(String nameOfEvent) {
        this.nameOfEvent = nameOfEvent;
    }

    public double getRegistrationFee() {
        return registrationFee;
    }

    public void setRegistrationFee(double registrationFee) {
        this.registrationFee = registrationFee;
    }
    void registerEvent() {
       if(this.nameOfEvent.equalsIgnoreCase("ShakeALeg")){
           this.registrationFee=100;
       }
       else if(this.nameOfEvent.equalsIgnoreCase("Sing&Win")){
           this.registrationFee=150;
       }
       else if(this.nameOfEvent.equalsIgnoreCase("Actathon")){
           this.registrationFee=70;
       }
       else if(this.nameOfEvent.equalsIgnoreCase("PlayAway")){
           this.registrationFee=130;
       }
       else{
           throw new IllegalArgumentException("Invalid Argument");
       }
    }
    void display(String name,double registrationFee) {
        System.out.println("Thank You "+this.name+" for your participation.Your Registration fee is "+this.registrationFee);
    }

}
class SingleEventRegistration extends EventRegistration {
   int participantNo;


   SingleEventRegistration(String name, String nameOfEvent, int participantNo) {
       super(name, nameOfEvent);
       this.participantNo = participantNo;

   }
    public int getParticipantNo() {
        return participantNo;
    }

    public void setParticipantNo(int participantNo) {
        this.participantNo = participantNo;
    }

    @Override
    void registerEvent() {
        if(this.nameOfEvent.equalsIgnoreCase("ShakeALeg")){
            this.registrationFee=100;
        }
        else if(this.nameOfEvent.equalsIgnoreCase("Sing&Win")){
            this.registrationFee=150;
        }
        else if(this.nameOfEvent.equalsIgnoreCase("PlayAway")){
            this.registrationFee=130;
        }
        else{
            throw new IllegalArgumentException("Invalid Argument");
        }
        print();
    }
void print(){
       super.display(this.name,this.registrationFee);
    System.out.println("You are participant no: "+this.participantNo);
}
}
class TeamEventRegistration extends EventRegistration {
    int noOfParticipants;
    int teamNo;
     TeamEventRegistration(String name, String nameOfEvent, int noOfParticipants, int teamNo) {
         super(name, nameOfEvent);
         this.noOfParticipants = noOfParticipants;
         this.teamNo = teamNo;
     }
    public int getNoOfParticipants() {
        return noOfParticipants;
    }

    public void setNoOfParticipants(int noOfParticipants) {
        this.noOfParticipants = noOfParticipants;
    }

    public int getTeamNo() {
        return teamNo;
    }

    public void setTeamNo(int teamNo) {
        this.teamNo = teamNo;
    }
    void registerEvent() {
        if(this.nameOfEvent.equalsIgnoreCase("ShakeALeg")){
            this.registrationFee=50*noOfParticipants;
        }
        else if(this.nameOfEvent.equalsIgnoreCase("Sing&Win")){
            this.registrationFee=60*noOfParticipants;
        }
        else if(this.nameOfEvent.equalsIgnoreCase("Actathon")){
            this.registrationFee=80*noOfParticipants;
        }
        else if(this.nameOfEvent.equalsIgnoreCase("PlayAway")){
            this.registrationFee=100*noOfParticipants;
        }
        else{
            throw new IllegalArgumentException("Invalid Argument");
        }
        print();
    }
    void print(){
        super.display(this.name,this.registrationFee);
        System.out.println("You are participant no: "+this.teamNo);
    }
}