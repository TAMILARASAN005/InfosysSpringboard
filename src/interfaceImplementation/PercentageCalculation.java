package interfaceImplementation;

import java.util.Scanner;

public class PercentageCalculation {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1.Input(For Trainee)\n2.Input(For Intern");
        int choice=input.nextInt();
        if(choice==1){
            System.out.println("Enter the Marks Secured");
            int marks=input.nextInt();
            DataProvider trainee=new Trainee(marks);
            trainee.calcPercentage();
        }
        else if(choice==2){
            System.out.println("Enter the Marks Secured");
            int marks=input.nextInt();
            if(marks>7200){
                throw new IllegalArgumentException("Invalid marks");
            }
            System.out.println("Enter the Grace marks");
            int grace=input.nextInt();
            if(grace>800){
                throw new IllegalArgumentException("Invalid marks");
            }
            DataProvider intern=new Intern(marks,grace);
            intern.calcPercentage();
        }
    }
}
