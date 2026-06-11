package superKeyword;

import java.util.Scanner;

public class ShowYourTalentRegistration {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.Single Event Registration\n2.TeamEventRegistration");
        int choice=sc.nextInt();
        switch(choice) {
            case 1:
                System.out.println("Enter your name");
                String name = sc.next();
                String eventName=getEventNameForSingleEventRegistration();
                System.out.println("Enter participant No");
                int pNo = sc.nextInt();

                SingleEventRegistration ser=new SingleEventRegistration(name,eventName,pNo);
                ser.registerEvent();

                break;


            case 2:
                System.out.println("Enter your name");
                String name1 = sc.next();
                String event1 = getEventNameForTeamEventRegistration();
                System.out.println("Enter Team No");
                int tNo = sc.nextInt();
                System.out.println("No of Participants");
                int part=sc.nextInt();
                TeamEventRegistration ter=new TeamEventRegistration(name1,event1,part,tNo);
                ter.registerEvent();

                break;

                default:
                    System.out.println("Invalid  choice");


        }

    }
    static String getEventNameForSingleEventRegistration() {
        Scanner sc=new Scanner(System.in);
        System.out.println("ShakeALeg\t100\nSing&Win\t150\nPlayAway\t130");
        String event=sc.nextLine();
        return event;

    }
    static String getEventNameForTeamEventRegistration() {
        Scanner sc=new Scanner(System.in);
        System.out.println("ShakeALeg\t50\nSing&Win\t60\nActathon\t80\nPlayAway\t100");
        String name=sc.nextLine();
        return name;
    }
}
