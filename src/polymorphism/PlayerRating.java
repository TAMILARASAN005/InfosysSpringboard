package polymorphism;

import java.util.Scanner;

public class PlayerRating {
    int playerPosition;
    String playerName;
    float criticOneRating;
    float criticTwoRating;
    float criticThreeRating;
    float averageRating;
    char category;
    PlayerRating(int playerPosition,String playerName){
        this.playerPosition=playerPosition;
        this.playerName=playerName;
    }
    PlayerRating(int playerPosition,String playerName,float criticOneRating,float criticTwoRating,float criticThreeRating){
        this.playerPosition=playerPosition;
        this.playerName=playerName;
        this.criticOneRating=criticOneRating;
        this.criticTwoRating=criticTwoRating;
        this.criticThreeRating=criticThreeRating;
    }
    PlayerRating(int playerPosition,String playerName,float criticOneRating,float criticTwoRating){
        this.playerPosition=playerPosition;
        this.playerName=playerName;
        this.criticOneRating=criticOneRating;
        this.criticTwoRating=criticTwoRating;
    }
    void calculateAverageRating(float criticOneRating, float criticTwoRating, float criticThreeRating){
        this.averageRating=(criticOneRating+criticTwoRating+criticThreeRating)/(float)3;

    }
    void calculateAverageRating(float criticOneRating,float criticTwoRating){
        this.averageRating=(criticOneRating+criticTwoRating)/(float)2;
    }
    void calculateCategory(){
        if(this.averageRating>(float)8){
            this.category='A';
        }
        else if(this.averageRating>(float)5 && this.averageRating<=(float)8){
            this.category='B';
        }
        else if(this.averageRating>(float)0 && this.averageRating<=(float)5){
            this.category='C';
        }
    }
    void display(){
        System.out.println("The player Name is "+this.playerName);
        System.out.println("The Player Position is "+this.playerPosition);

        System.out.println("The average rating is "+this.averageRating);
        System.out.println("The Category is "+this.category);


    }

    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Player Position");
        int playerPosition=sc.nextInt();
        System.out.println("player Name");
        String playerName=sc.next();
        System.out.println("no of critics");
        int count=sc.nextInt();
        if(count==2) {
            System.out.println("CriticOneRatings");
            float criticOneRating = sc.nextFloat();
            System.out.println("CriticTwoRatings");
            float criticTwoRating = sc.nextFloat();
            PlayerRating pr=new PlayerRating(playerPosition,playerName,criticOneRating,criticTwoRating);
            pr.calculateAverageRating(criticOneRating,criticTwoRating);
            pr.calculateCategory();
            pr.display();
        }
        else if(count==3){
            System.out.println("CriticOneRatings");
            float criticOneRating = sc.nextFloat();
            System.out.println("CriticTwoRatings");
            float criticTwoRating = sc.nextFloat();
            System.out.println("CriticThreeRatings");
            float  criticThreeRating = sc.nextFloat();

            PlayerRating pr=new PlayerRating(playerPosition,playerName,criticOneRating,criticTwoRating,criticThreeRating);
            pr.calculateAverageRating(criticOneRating,criticTwoRating,criticThreeRating);
            pr.calculateCategory();
            pr.display();
        }
    }
}
