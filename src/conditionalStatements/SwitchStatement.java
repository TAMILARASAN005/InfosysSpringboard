package conditionalStatements;

import java.util.Scanner;

import static conditionalStatements.FunCalculator.armStrongNumber;

public class SwitchStatement {




    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Choice");
        int choice=sc.nextInt();
        System.out.println("Enter number");
        int number=sc.nextInt();
        switch (choice){
            case 1:
              boolean status=  FunCalculator.armStrongNumber(number);
                System.out.println(status?"perfect number":"Not perfect Number");

              case 2:
                  boolean status2= FunCalculator.luckyNumber(number);
                  System.out.println(status2?"lucky number":"Not luckyNumber");
                  break;
            default:
                System.out.println("Oops! Invalid choice!");

        }
    }

}
